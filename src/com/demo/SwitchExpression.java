package com.demo;

import java.util.Scanner;

public class SwitchExpression {
	public static void main(String[] args) {
		Scanner sc = new  Scanner(System.in);
		System.out.println("Enter day..");
		int day = sc.nextInt();
		String dayName = switch(day) {
		case 1 -> "Sunday";
		case 2 -> "Monday";
		case 3 -> "Tuesday";
		case 4 -> "Wednesday";
		case 5 -> "Thrusday";
		case 6 -> "Friday";
		case 7 -> "Saturday";
		default -> "Unknown Day";
		};
		System.out.println(dayName);
		System.out.println("All days");
	}

}
