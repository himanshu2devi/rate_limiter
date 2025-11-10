package LeakeyBucket;


import LeakeyBucket.LeakyBucketRateLimiter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
      
        LeakyBucketRateLimiter leakyBucket = new LeakyBucketRateLimiter(5, 1);


        System.out.println("\n=== Leaky Bucket Test ===");
        for (int i = 1; i <= 10; i++) {
            boolean allowed = leakyBucket.allowRequest();
            System.out.printf("Request %d -> %s (bucket fill: %.2f)%n", i, allowed, leakyBucket.getCurrentWaterLevel());
            Thread.sleep(300);
        }
    }
}
