package com.challenge.backend.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.challenge.backend.entity.CallHistory;
import com.challenge.backend.repository.CallHistoryRepository;

@Service
public class HistoryAsyncService {

   private final CallHistoryRepository repository;

    public HistoryAsyncService(CallHistoryRepository repository) {
        this.repository = repository;
    }

     @Async
    public void saveHistory(Double num1, Double num2, Double result) {

        CallHistory history = new CallHistory();


        history.setNum1(num1);
        history.setNum2(num2);
        history.setResult(result);
        repository.save(history);
        
    }

}
