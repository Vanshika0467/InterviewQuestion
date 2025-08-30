package com.stringQuestions;

public class StringReverse {

	public static void main(String[] args) {
		String str = "Vanshika";
		
		//using sb
		StringBuilder sb = new StringBuilder(str);
		sb.reverse();
		System.out.println(sb);
		System.out.println("=================");
		
		// Using manual loop
		for(int i = str.length()-1; i >= 0; i--) {
			System.out.print(str.charAt(i));
		}
	}
}
