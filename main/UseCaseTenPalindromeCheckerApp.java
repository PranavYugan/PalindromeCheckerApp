package com.seveneleven.palindromecheckerapp.main;

import java.util.*;

public class UseCaseTenPalindromeCheckerApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		String normalized1=input.replaceAll("\\s", "");
		String normalized =normalized1.toLowerCase();
		int k=normalized.length()-1;
		boolean isPalindrome=true;
		
		for(int i=0;i<normalized.length()/2;i++) {
			if(normalized.charAt(i)!=normalized.charAt(k)) {
				isPalindrome=false;
			}
			k--;

		}
		System.out.println("Input : " + input);
		System.out.println("Is It a Palindrome ? : " + isPalindrome);
	}

}
