package com.codegnan.fundamentals;

import java.util.Scanner;

public class Divisibleby5 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int number = scanner.nextInt();
		String result = (number % 5 == 0) ? "Divisible by 5" : "Not Divisible by 5";
		System.out.println(result);
        scanner.close();
	}

}
