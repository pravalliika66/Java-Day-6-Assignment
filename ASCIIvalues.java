package com.codegnan.fundamentals;

import java.util.Scanner;

public class ASCIIvalues {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        char ch = scanner.next().charAt(0);
      //syntax (condition)?exp1:exp2;
        int asciiValue = (ch >=0) ? (int) ch: 0;
        System.out.println(asciiValue);
        scanner.close();
	}

}
