package com.seveneleven.palindromecheckerapp.main;

import java.util.Scanner;

/**
 * MAIN CLASS
 * 
 * Use Case 12 : Strategy Pattern for Palindrome Algorithms
 * 
 * Description:
 * This class demonstrates how different palindrome
 * validation algorithms can be selected dynamically
 * at runtime using the strategy design pattern.
 * 
 * No performance comparison is done in this use case.
 * The focus is purely on algorithm interchangeability.
 * 
 * The goal is to teach extensible algorithm design.
 * 
 * @author Developer
 * @version 12.0
 */
public class UseCaseTwelvePalindromeCheckerApp {

	public static void main(String[] args) {
		StackStrategy stackCheck=new StackStrategy();
		DequeStrategy dequeCheck=new DequeStrategy();
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		System.out.println("Input : " + input );
		System.out.println("Is Palindrome ? :(Using Stack) " + stackCheck.check(input));
		System.out.println("Is Palindrome ? :(Using Deque) " + dequeCheck.check(input));

	}

}
