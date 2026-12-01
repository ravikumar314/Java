public class RateLimiter {
    
    RateLimitStrategy strategy;

    public  RateLimiter(RateLimitStrategy strategy){
        this.strategy = strategy;
    }
    
    public boolean allowRequest(String key){
        return strategy.allowRequest(key);
    }

    public int getRemainingQuota(String key){
        return strategy.getRemainingQuota(key);
    }

    public void changeStrategy(RateLimitStrategy strategy){
        this.strategy = strategy;
    }
} 