package com.spsoft;

import java.util.*;

public class FirstClassFunctions {
    // Functional interface definition
    @FunctionalInterface
    interface MyFunction {
        int apply(int x, int y);
    }
    // Assigning function to variables as lambda expression
    public static MyFunction addition = (x, y) -> x + y;
    public static MyFunction subtraction = (x, y) -> x + y;

    //Pass a function as argument to another function
    public static int calculate(MyFunction function, int a, int b) {
        return function.apply(a, b);
    }
    // Returns a function
    public static MyFunction getMultiplier() {
        return (x, y) -> x * y;
    }
    //Storing function in data structure
    public static Map<String,MyFunction> mapFunctions = new HashMap<>() {
        {
            put("addition", addition);
            put("subtraction", subtraction);
        }
    };
    public static int calculateByName(String functionName, int a, int b) {
        return mapFunctions.get(functionName).apply(a, b);
    }
    public static void main(String[] args) {
        // Passing a lambda expression as an argument to a method
        int resultAddition = calculate(addition, 5, 3);
        System.out.println("Result Addition: " + resultAddition); // Output: Result: 8

        // Returning a lambda expression from a method
        MyFunction multiply = getMultiplier();
        int product = calculate(multiply, 6, 2);
        System.out.println("Result Multiplication: " + product); // Output: Product: 8

        int resultSubtraction = calculateByName("subtraction",10,3);
        System.out.println("Result Subtraction: "+ resultSubtraction);
    }
}
