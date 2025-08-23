package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
        PowerOfNumber powerOfNumber = new PowerOfNumber();

        System.out.println(powerOfNumber.definePowerOfNumber());

        System.out.println(powerOfNumber.calculatePower(2, 1));    
        System.out.println(powerOfNumber.calculatePower(2, 2));    
        System.out.println(powerOfNumber.calculatePower(2, 5));    
        System.out.println(powerOfNumber.calculatePower(2, 10));   
        System.out.println(powerOfNumber.calculatePower(-10, 2));  
        System.out.println(powerOfNumber.calculatePower(10, -2));  
        System.out.println(powerOfNumber.calculatePower(10, 0));   
        System.out.println(powerOfNumber.calculatePower(0, 2));    
        System.out.println(powerOfNumber.calculatePower(0, 0));    
        }
}
