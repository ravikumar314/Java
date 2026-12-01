public interface RateLimitStrategy {
    boolean allowRequest(String key);
    int getRemainingQuota(String key);
    void cleanupInactive(long idleThresholdMillis);
}
