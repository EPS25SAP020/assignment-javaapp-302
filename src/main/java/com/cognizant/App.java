package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
    	PowerOfNumber powerOfNumber = new PowerOfNumber();
    	int result = powerOfNumber.calculatePower(2,3);
    	System.out.println(result);
    }
}