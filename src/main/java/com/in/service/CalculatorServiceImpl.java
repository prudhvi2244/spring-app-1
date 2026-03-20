package com.in.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService {

    @Override
    public int add(int firstNumber, int secondNumber) {
        return firstNumber+secondNumber;
    }
}
