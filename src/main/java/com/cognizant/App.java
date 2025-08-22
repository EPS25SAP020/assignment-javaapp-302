package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
        PowerOfNumber power = new PowerOfNumber();

        System.out.println(power.definePowerOfNumber());

        int result = power.calculatePower(2, 5);
        System.out.println("2^5 = " + result);
    }
}
