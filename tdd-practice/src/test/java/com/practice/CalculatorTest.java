package com.practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;

class CalculatorTest{
    private Calculator calculator;
    @BeforeEach
    void setup(){
        calculator=new Calculator();
    }

    @Test
    void shouldReturnZeroForEmptyString() {
        assertEquals(0, calculator.add(""));
    }

    @Test
    void shouldReturnSingleNumber(){
        assertEquals(5, calculator.add("5"));
    }

    @Test
    void shouldAddTwoCommaSeperatedNumbers(){
        assertEquals(6, calculator.add("1,5"));
    }

    @Test
    void shouldAddMultipleNumbers(){
        assertEquals(10, calculator.add("1,2,3,4"));
    }

    @Test
    void shouldSupportNewlineSeperators(){
        assertEquals(6, calculator.add("1\n2,3"));
    }
    
}