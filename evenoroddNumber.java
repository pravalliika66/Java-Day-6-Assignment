package com.codegnan.fundamentals;

import java.util.Scanner;

public class evenoroddNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		 System.out.println("Enter the number");
		 int number=sc.nextInt();
		//syntax (condition)?exp1:exp2;
		 String result1=(number%2==0)?"Even number":"Odd number";
		 System.out.println(result1);
		 sc.close();

	}

}
