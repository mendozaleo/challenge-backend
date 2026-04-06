package com.challenge.backend.client;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class PercentageClient {

      private final Random random = new Random();
    
    public Double getPercentage() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return 1 + (4 * random.nextDouble());
    }
}
