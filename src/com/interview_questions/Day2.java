package com.interview_questions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Day2 {
	
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Radheshyam","Radharaman","Vanshika","Amit","Noah","Nick","Jessica","Mahi","Pari");
		
		names.forEach(System.out::println);
		
		System.out.println("=====================");
		
		//Sorting in Ascending order
		Collections.sort(names);
		System.out.println(names);
		System.out.println("=====================");
		
		//Custom Sorting : Sort by name length		
		Collections.sort(names, (o1,o2) -> o1.length() - o2.length());
		System.out.println(names);
		System.out.println("=====================");
		
		//Sorting in Descending order
		names.sort(Collections.reverseOrder());
		System.out.println(names);
		System.out.println("=====================");
		
		//Reverse the list order
		Collections.reverse(names);
		System.out.println(names);
	}

}
