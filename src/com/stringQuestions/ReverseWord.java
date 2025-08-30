package com.stringQuestions;

public class ReverseWord {
	
	public static void main(String[] args) {
		String str = "My name is vanshika";
		
		String[] s = str.split(" ");
		for(int i = s.length-1; i >= 0; i--) {
			System.out.println(s[i]);
		}
	}

}
