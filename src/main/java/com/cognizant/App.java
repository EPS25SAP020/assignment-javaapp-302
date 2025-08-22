package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
    	PowerOfNumber powerOfNumber = new PowerOfNumber();
    	
    	String define = powerOfNumber.definePowerOfNumber();
    	//System.out.println(define);
    	
    	int result = powerOfNumber.calculatePower(2, 2);
    	//System.out.println(result);
    }
}