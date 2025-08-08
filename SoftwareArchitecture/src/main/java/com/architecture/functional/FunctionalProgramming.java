package com.architecture.functional;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Contoh implementasi Functional Programming di Java
 */
public class FunctionalProgramming {

	// Fungsi murni (pure function) - tidak ada side effect, output hanya tergantung
	// input
	public static int pureFunction(int x, int y) {
		return x * x + y * y;
	}

	// Higher-order function - menerima fungsi sebagai parameter
	public static List<Integer> mapList(List<Integer> list, Function<Integer, Integer> func) {
		return list.stream().map(func).collect(Collectors.toList());
	}

	// Contoh penggunaan stream dan lambda
	public static List<Integer> filterAndSquare(List<Integer> numbers) {
		return numbers.stream().filter(n -> n % 2 == 0) // Filter bilangan genap
				.map(n -> n * n) // Kuadratkan
				.collect(Collectors.toList());
	}

	// Rekursi sebagai pengganti loop
	public static int factorial(int n) {
		if (n <= 1)
			return 1;
		return n * factorial(n - 1);
	}
}