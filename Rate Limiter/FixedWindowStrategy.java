import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class FixedWindowStrategy implements RateLimitStrategy {

    private final RateLimitConfig config;
    Map<String, FixedWindowState> clients = new  ConcurrentHashMap<>();

    public  FixedWindowStrategy(RateLimitConfig config){
        this.config = config;
    }


    @Override
    public boolean allowRequest(String key) {
        
        AtomicBoolean allowed = new AtomicBoolean(false);
        long now = System.currentTimeMillis();
        

        clients.compute(key, (k, state) -> {

            if(state == null){
                state = new FixedWindowState();
                state.windowStart = now;
            }

            if(now - state.windowStart >= config.getWindowMillis()){
                state.requestCount = 0;
                state.windowStart = now;
            }

            state.lastAccessTime = now;

            if(state.requestCount < config.getMaxRequests()){
                state.requestCount++;
                allowed.set(true);
            }

            return state;
        });

        return allowed.get();
    }

    @Override
    public int getRemainingQuota(String key) {

        FixedWindowState state = clients.get(key);
        long now = System.currentTimeMillis();

        if(state == null)
            return config.getMaxRequests();

        if(now - state.windowStart > config.getWindowMillis())
            return config.getMaxRequests();
       

        return Math.max(0, config.getMaxRequests() - state.requestCount);
       
    }


    @Override
    public void cleanupInactive(long idleThresholdMillis) {
        
        long cutoff = System.currentTimeMillis() - config.getWindowMillis();

        clients.forEach((key, state) -> {

            clients.computeIfPresent(key, (k, current) -> {

                if (current.lastAccessTime <= cutoff) {
                    return null;
                }

                return current;
            });
        });

    }
    
}
