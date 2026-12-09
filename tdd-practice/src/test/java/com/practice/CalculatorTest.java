package com.practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest{
@Test
void shouldReturnZeroForEmptyString() {

    Calculator calculator = new Calculator();

    assertEquals(0, calculator.add(""));
}
    
}