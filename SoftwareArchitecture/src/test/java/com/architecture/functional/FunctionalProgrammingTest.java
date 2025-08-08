package com.architecture.functional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionalProgrammingTest {

    @Test
    void testPureFunction() {
        assertEquals(25, FunctionalProgramming.pureFunction(3, 4));
        System.out.println("Pure function result: " + FunctionalProgramming.pureFunction(3, 4));
    }

    @Test
    void testHigherOrderFunction() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        Function<Integer, Integer> square = x -> x * x;
        List<Integer> squared = FunctionalProgramming.mapList(numbers, square);
        assertEquals(Arrays.asList(1, 4, 9, 16), squared);
        System.out.println("Higher-order function result: " + squared);
    }

    @Test
    void testStreamOperations() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> result = FunctionalProgramming.filterAndSquare(numbers);
        assertEquals(Arrays.asList(4, 16, 36), result);
        System.out.println("Stream operations result: " + result);
    }

    @Test
    void testRecursion() {
        assertEquals(120, FunctionalProgramming.factorial(5));
        System.out.println("Factorial using recursion: " + FunctionalProgramming.factorial(5));
    }
}