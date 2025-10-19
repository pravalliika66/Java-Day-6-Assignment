package com.codegnan.fundamentals;

import java.util.Scanner;

public class Leapyear {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int year = scanner.nextInt();
		String result = ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) 
                ? "Leap Year" 
                : "Not a Leap Year";
		System.out.println(result);

        scanner.close();
	}

}
