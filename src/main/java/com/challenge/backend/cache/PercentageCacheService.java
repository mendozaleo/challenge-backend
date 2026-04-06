package com.challenge.backend.cache;

import org.springframework.stereotype.Service;

@Service
public class PercentageCacheService {
    
    private Double percentage;
    private long expirationTime;

    private static final long CACHE_DURATION = 30000;

    public Double get() {

        if (percentage == null) {
            return null;
        }

        if (System.currentTimeMillis() > expirationTime) {
            return null;
        }

        return percentage;
    }

     public void save(Double percentage) {
        this.percentage = percentage;
        this.expirationTime = System.currentTimeMillis() + CACHE_DURATION;
    }
}
