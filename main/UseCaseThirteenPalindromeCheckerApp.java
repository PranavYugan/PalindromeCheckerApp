package com.seveneleven.palindromecheckerapp.main;

import java.util.Scanner;

/**
 * MAIN CLASS
 * 
 * Use Case 13: Performance Comparison
 * 
 * Description:
 * This class measures and compares the excution
 * performance of palindrome validation algorithms.
 * 
 * At this stage , the application:
 * - Uses a palindrome strategy implementation
 * - Captures execution start and end time
 * - Calculates total execution duration
 * - Displays benchmarking results
 * 
 * This use case purely focuses on performance
 * measurement and algorithm comparison.
 * 
 * This goal is to introduce benchmarking concepts.
 * 
 * @author Developer
 * @version 13.0
 */
public class UseCaseThirteenPalindromeCheckerApp {
	/**
	 * Application entry point for UC13
	 * 
	 * @param args Command-line arguments
	 * 
	 */
	public static void main(String[] args) {
		StackStrategy stackCheck=new StackStrategy();
		DequeStrategy dequeCheck=new DequeStrategy();
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		System.out.println("Input : " + input );
		System.out.println("Is Palindrome ? :(Using Stack) " + stackCheck.check(input));
		System.out.println("Execution Time : " + stackCheck.getFinalExecutiontime());
		System.out.println("Is Palindrome ? :(Using Deque) " + dequeCheck.check(input));
		System.out.println("Execution Time : " + dequeCheck.getFinalExecutiontime());

	}

}