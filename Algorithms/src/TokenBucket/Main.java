package TokenBucket;

import TokenBucket.TokenBucketRateLimiter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TokenBucketRateLimiter tokenBucket = new TokenBucketRateLimiter(5, 1, 1000);
       

        System.out.println("=== Token Bucket Test ===");
        for (int i = 1; i <= 10; i++) {
            boolean allowed = tokenBucket.allowRequest();
            System.out.printf("Request %d -> %s (tokens: %.2f)%n", i, allowed, tokenBucket.getAvailableTokens());
            Thread.sleep(300);
        }

      
    }
}
