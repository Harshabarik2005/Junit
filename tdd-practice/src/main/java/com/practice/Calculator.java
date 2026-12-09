package com.practice;

public class Calculator{
    public int add(String numbers){
        if(numbers.isEmpty()){
            return 0;
        }
        
        String[] values = numbers.split("[,\n]");

        int sum=0;

        for(String value:values){
            sum+=Integer.parseInt(value);
        }

        return sum;
    }
}
