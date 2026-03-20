package com.in.service;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
@Slf4j
@ExtendWith(MockitoExtension.class)
class CalculatorServiceImplTest {

    @Test
    @DisplayName("Testing Add Methods with Positive Numbers")
    void testAddWithPositiveNumbers(){
        log.info("Add Method with Positive Numbers");
        CalculatorService calculatorService = new CalculatorServiceImpl();
        var actual= calculatorService.add(1,2);
        assertEquals(3,actual);
    }

}