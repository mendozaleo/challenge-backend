package com.challenge.backend.service;

import org.springframework.stereotype.Service;

@Service
public class CalculationService {

    public Double calculate(Double num1, Double num2) {
        // 1. Suma base
        Double sumaBase = num1 + num2;
        // 2. Simulación de porcentaje externo
        Double percentage = 2.0;

        Double resultadoFinal = sumaBase + percentage;
        
        return resultadoFinal;
    }
}
