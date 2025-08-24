package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
        PowerOfNumber power = new PowerOfNumber();

        System.out.println(power.definePowerOfNumber());

        // Sample test cases
        System.out.println(PowerOfNumber.calculatePower(2, 1));   // 2
        System.out.println(PowerOfNumber.calculatePower(2, 2));   // 4
        System.out.println(PowerOfNumber.calculatePower(2, 5));   // 32
        System.out.println(PowerOfNumber.calculatePower(2, 10));  // 1024
        System.out.println(PowerOfNumber.calculatePower(-10, 2)); // -1
        System.out.println(PowerOfNumber.calculatePower(10, -2)); // -1
        System.out.println(PowerOfNumber.calculatePower(-10, -2));// -1
        System.out.println(PowerOfNumber.calculatePower(10, 0));  // -2
        System.out.println(PowerOfNumber.calculatePower(0, 2));   // -2
        System.out.println(PowerOfNumber.calculatePower(0, 0));   // -2
    }
}
