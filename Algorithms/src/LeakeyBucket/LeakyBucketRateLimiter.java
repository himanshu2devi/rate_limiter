package LeakeyBucket;

public class LeakyBucketRateLimiter {
    private final int capacity;          // Max requests that can wait
    private final double leakRatePerSec; // How many requests leak (processed) per second
    private double water;                // Current fill level (requests in bucket)
    private long lastLeakTimestamp;

    public LeakyBucketRateLimiter(int capacity, double leakRatePerSec) {
        this.capacity = capacity;
        this.leakRatePerSec = leakRatePerSec;
        this.water = 0.0;
        this.lastLeakTimestamp = System.currentTimeMillis();
    }

    private synchronized void leak() {
        long now = System.currentTimeMillis();
        double elapsed = (now - lastLeakTimestamp) / 1000.0;
        double leaked = elapsed * leakRatePerSec;

        water = Math.max(0.0, water - leaked);
        lastLeakTimestamp = now;
    }

    public synchronized boolean allowRequest() {
        leak();
        if (water < capacity) {
            water += 1;  // Add new request
            return true; // request accepted
        } else {
            return false; // bucket full → reject
        }
    }

    public synchronized double getCurrentWaterLevel() {
        leak();
        return water;
    }
}