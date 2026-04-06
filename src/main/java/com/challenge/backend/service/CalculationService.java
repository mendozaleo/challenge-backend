package com.challenge.backend.service;


import org.springframework.stereotype.Service;

import com.challenge.backend.async.HistoryAsyncService;
import com.challenge.backend.cache.PercentageCacheService;
import com.challenge.backend.client.PercentageClient;
import com.challenge.backend.dto.CalculationResponse;

@Service
public class CalculationService {

  private final PercentageCacheService cacheService;
  private final PercentageClient percentageClient;
  private final HistoryAsyncService historyAsyncService;

 public CalculationService(PercentageClient percentageClient,
                          PercentageCacheService cacheService,
                          HistoryAsyncService historyAsyncService) {
    this.percentageClient = percentageClient;
    this.cacheService = cacheService;
    this.historyAsyncService = historyAsyncService;
}

    public CalculationResponse calculate(Double num1, Double num2) {
       
    Double percentage = cacheService.get();

    if (percentage == null) {
        try {
            percentage = percentageClient.getPercentage();
            cacheService.save(percentage);
        } catch (Exception e) {
            percentage = cacheService.get();
            if (percentage == null) {
                throw new RuntimeException("Error obteniendo porcentaje");
            }
        }
    }

    Double result = (num1 + num2) + percentage;

    historyAsyncService.saveHistory(num1, num2, result);

    return new CalculationResponse(num1, num2, percentage, result);
   }
 
}
