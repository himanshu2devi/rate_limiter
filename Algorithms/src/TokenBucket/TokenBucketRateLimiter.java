package TokenBucket;



public class TokenBucketRateLimiter {
    private final long capacity;           // Max number of tokens
    private final long refillTokens;       // Tokens added per interval
    private final long refillIntervalMs;   // Interval duration in milliseconds
    private double currentTokens;
    private long lastRefillTimestamp;

    public TokenBucketRateLimiter(long capacity, long refillTokens, long refillIntervalMs) {
        this.capacity = capacity;
        this.refillTokens = refillTokens;
        this.refillIntervalMs = refillIntervalMs;
        this.currentTokens = capacity;
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    private synchronized void refill() {
        long now = System.currentTimeMillis();
        long elapsed = now - lastRefillTimestamp;

        if (elapsed > 0) {
            double tokensToAdd = (elapsed / (double) refillIntervalMs) * refillTokens;
            currentTokens = Math.min(capacity, currentTokens + tokensToAdd);
            lastRefillTimestamp = now;
        }
    }

    public synchronized boolean allowRequest() {
        refill();
        if (currentTokens >= 1) {
            currentTokens -= 1;
            return true; // request allowed
        }
        return false; // rate-limited
    }

    public synchronized double getAvailableTokens() {
        refill();
        return currentTokens;
    }
}
