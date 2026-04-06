package com.challenge.backend.repository;



import com.challenge.backend.entity.CallHistory;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CallHistoryRepository extends JpaRepository<CallHistory, Long> {
    
}
