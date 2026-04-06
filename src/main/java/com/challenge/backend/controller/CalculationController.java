package com.challenge.backend.controller;

import org.springframework.web.bind.annotation.*;
import com.challenge.backend.dto.CalculationRequest;
import com.challenge.backend.dto.CalculationResponse;
import com.challenge.backend.service.CalculationService;
@RestController
@RequestMapping("/api")
public class CalculationController {

     private final CalculationService service;

    public CalculationController(CalculationService service) {
        this.service = service;
    }
    @PostMapping("/calculate")
    public CalculationResponse calculate(@RequestBody CalculationRequest request) {
       return service.calculate(request.getNum1(), request.getNum2());
    }
}
