package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
    	PowerOfNumber power= new PowerOfNumber();
    	
    	System.out.println("Definition: " + power.definePowerOfNumber());
        System.out.println("2^1 = " + power.calculatePower(2, 1));
        System.out.println("2^2 = " + power.calculatePower(2, 2));
        System.out.println("2^5 = " + power.calculatePower(2, 5));
        System.out.println("2^10 = " + power.calculatePower(2, 10));
        System.out.println("-10^2 = " + power.calculatePower(-10, 2));
        System.out.println("10^-2 = " + power.calculatePower(10, -2));
        System.out.println("0^2 = " + power.calculatePower(0, 2));
        System.out.println("10^0 = " + power.calculatePower(10, 0));
        System.out.println("0^0 = " + power.calculatePower(0, 0));
    	
    }
}