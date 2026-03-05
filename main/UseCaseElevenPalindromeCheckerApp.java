package com.seveneleven.palindromecheckerapp.main;

import java.util.*;

/**
 * MAIN CLASS
 * 
 * Use Case 11: Object-Oriented Palindrome Service
 * 
 * Description:
 * This class demonstrates palindrome validation using object-oriented design.
 * 
 * The PalindromeService is encapsulated inside a
 * PalindromeService class.
 * 
 * @author Developer
 * @version 11.0
 * 
 */
public class UseCaseElevenPalindromeCheckerApp {
	/**
	 * Application entry point for UC11.
	 * 
	 * @param args Command-line arguments.
	 */
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		PalindromeService palindrome=new PalindromeService();
		System.out.println("Input : " + input);
		System.out.println("Is Palindrome ? : " + palindrome.checkPalindrome(input));
	}

}

class PalindromeService{
	/**
	 * Checks palindrome.
	 * @param input Input string
	 * @return true if palindrome,else false.
	 * 
	 */
	public boolean checkPalindrome(String input) {
		int start=0;
		int end=input.length()-1;
		while(start<end) {
			if(input.charAt(start)!=input.charAt(end)) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
}
