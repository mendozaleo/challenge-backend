package com.challenge.backend.dto;

public class CalculationResponse {
    
    private Double num1;
    private Double num2;
    private Double percentage;
    private Double result;

    public CalculationResponse() {
    }

    public CalculationResponse(Double num1, Double num2, Double percentage, Double result) {
        this.num1 = num1;
        this.num2 = num2;
        this.percentage = percentage;
        this.result = result;
    }

    public Double getNum1() {
        return num1;
    }

    public void setNum1(Double num1) {
        this.num1 = num1;
    }

    public Double getNum2() {
        return num2;
    }

    public void setNum2(Double num2) {
        this.num2 = num2;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }
}
