package com.codegnan.fundamentals;

import java.util.Scanner;

public class Positive_negative {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
		 int num = scanner.nextInt();
		 String result = (num > 0) ? "Positive" : (num < 0) ? "Negative" : "Zero";
		 System.out.println(result);
         scanner.close();
	}

}
