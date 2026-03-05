package com.seveneleven.palindromecheckerapp.main;

import java.util.*;
import java.util.stream.Collectors;

/**
 * MAIN CLASS
 * 
 * Use Case 7 : Deque Based Optimized Palindrome Checker
 * 
 * Description:
 * This class validates a palindrome using a Deque
 * 
 * Characters are inserted into the deque and then compares
 * by removing elements from both ends:
 * 
 * - removeFirst()
 * - removeLast()
 * 
 * This avoids reversing the string and provides an 
 * efficient front to back comparison approach.
 * 
 * This use case demonstrates optimal bidirectional
 * traversal using deque.
 * 
 * @author Developer
 * @version 7.0
 * 
 * 
 */
public class UseCaseSevenPalindromeCheckerApp {
	/**
	 * Application entry point for UC7.
	 * 
	 * @param args Command line arguments
	 */
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		
		Deque<Character> deque=new ArrayDeque<>();
		/**
		 * This command first converts the string to int stream and then maps it to 
		 * characters of c , and then using the collectors package , it converts it to list
		 * and finally adds all of it to the deque. 
		 * 
		 */
		deque.addAll(input.chars().mapToObj(c -> (char) c).collect(Collectors.toList()));
		
		boolean isPalindrome=true;
		while(deque.size() >1) {
			if(deque.removeFirst()!=deque.removeLast()) {
				isPalindrome=false;
			}
		}
		System.out.println("Input : " + input);
		System.out.println("Is Palindrome ? : " + isPalindrome);
	}
	
}
