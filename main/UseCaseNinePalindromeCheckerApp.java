package com.seveneleven.palindromecheckerapp.main;

import java.util.*;

/**
 * MAIN CLASS
 * 
 * Use Case 9 : Recursive Palindrome Checker
 * 
 * Description:
 * This class validates a palindrome using recursion.
 * 
 * Characters are compared from the outer positions
 * moving inward using recursive calls.
 * 
 * The recursion stops when:
 * - All characters are matches, or
 * - A mismatch is found.
 * 
 * @author Developer
 * @version 9.0
 * 
 */
public class UseCaseNinePalindromeCheckerApp {
	/**
	 * Application entry point for UC9.
	 * 
	 * @param args Command-line arguments.
	 */
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		int start=0;
		int end=input.length()-1;
		System.out.println("Input : " + input);
		System.out.println("Is Palindrome ? :" + check(input,start,end));
	}
	public static boolean check(String s,int start,int end) {
		if(start > end) {
			return true;
		}
		
		if(s.charAt(start)!=s.charAt(end)) {
			return false;
		}
		return check(s,start + 1,end - 1);
		
	}

}
