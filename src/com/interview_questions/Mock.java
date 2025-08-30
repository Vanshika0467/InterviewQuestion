package com.interview_questions;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Mock {
	public static void main(String[] args) {
		
		// Creating a number list
		List<Integer> numList = new ArrayList<Integer>();
		
		//Adding number in a list
		numList.add(12);
		numList.add(24);
		numList.add(34);
		numList.add(45);
		
		Optional<Integer> largest = numList.stream().distinct().sorted((a,b)->b.compareTo(a)).skip(1).findFirst();
	    System.out.println("Second largest is : " + largest);
	}

}
