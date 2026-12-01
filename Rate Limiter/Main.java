public class Main {
    public static void main(String[] args) {
        
        RateLimitConfig config = new RateLimitConfig(1, 60_000);
        RateLimiter limiter = new RateLimiter(new FixedWindowStrategy(config));

        System.out.println(limiter.allowRequest("user-101"));
        System.out.println(limiter.allowRequest("user-101"));

    }
}
