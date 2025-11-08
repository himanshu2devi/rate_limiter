package com.example.ratelimiter.service;

import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimitService {
    private static final int LIMIT = 5;
    private static final int WINDOW = 10;

    private final Map<String, RequestBucket> buckets = new ConcurrentHashMap<>();

    public boolean allowRequest(String clientIp) {
        long now = Instant.now().getEpochSecond();
        buckets.putIfAbsent(clientIp, new RequestBucket(now, 0));
        RequestBucket bucket = buckets.get(clientIp);

        synchronized (bucket) {
            if (now - bucket.timestamp >= WINDOW) {
                bucket.timestamp = now;
                bucket.count = 1;
                return true;
            } else {
                if (bucket.count < LIMIT) {
                    bucket.count++;
                    return true;
                } else {
                    return false;
                }
            }
        }
    }

    private static class RequestBucket {
        long timestamp;
        int count;
        RequestBucket(long t, int c) { timestamp = t; count = c; }
    }
}
