package com.spsoft.leetcode.medium;

import java.util.*;
import java.util.function.*;

public class Main {
    static Predicate<Integer> condition = x -> x % 2 == 0;
    static Consumer<Integer> consumer = x -> {
        System.out.print((x * x) + " ");
    };

    // numbers = 1,3,4,5,6
    public static List<Integer> filterList(List<Integer> numbers, Predicate<Integer> condition) {
        return numbers.stream().filter(condition).toList(); //output: 4,6
    }


    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // Define the square function
        Function<Integer, Integer> square = x -> x * x;

        // Create a function to sum the squares of the list
        Function<Void, Integer> sumSquares = unused ->
                numbers.stream().map(square).reduce(0, Integer::sum);

        // Use andThen to format the result as a string
        Function<Void, String> resultAsString = sumSquares.andThen(sum -> "The sum of squares is: " + sum);

        // Calculate the result
        String result = resultAsString.apply(null);

        System.out.println(result); // Output: "The sum of squares is: 55"
    }


    public static void consumeFromList(List<Integer> numbers, Consumer<Integer> consumer) {
        numbers.forEach(consumer); //output: 4,6
    }
}
