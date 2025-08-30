package com.interview_questions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 {
	
	// Convert a list into map where map key is string like apple banana 
	//and value is key length like apple is key so value is 5
	
	public static void main(String[] args) {
	
		List<String> list = List.of("apple","banana","cherry");
		
		Map<String,Integer> map = list.stream().collect(Collectors.toMap(value-> value, value->value.length() ));
		
		System.out.println(map);
		
		System.out.println("================================================");
		
		 List<String> fruits = List.of("apple", "banana", "cherry");
	        
	        Map<String, Integer> fruitLengthMap = new HashMap<String, Integer>();
	        
	        for (String fruit : fruits) {
	            fruitLengthMap.put(fruit, fruit.length());
	        }
	        
	        System.out.println(fruitLengthMap);
	}

}
