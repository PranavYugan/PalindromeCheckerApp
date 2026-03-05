package com.seveneleven.palindromecheckerapp.main;

import java.util.*;


/**
 * MAIN CLASS
 * 
 * Use Case 6 : Queue + Stack Fairness Check
 * 
 * Description:
 * This class demonstrates palindrome validation using two different data structures:
 * 
 * - Queue(FIFO)
 * - Stack(LIFO)
 * 
 * Characters are inserted into both data structures and then compared 
 * by removing from the front of the queue and the top of the stack.
 * 
 * If all characters match, the input string is conformed
 * as a palindrome.
 * 
 * This use case helps us understand how FIFO and LIFO behaviours 
 * can be combined for symmetric comparison.
 * 
 * @author Developer
 * @version 6.0
 * 
 
 * 
 */
public class UseCaseSixPalindromeCheckerApp {
	
	/**
	 * Application entry point for UC6.
	 * 
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		Queue<Character> queue=new LinkedList<>();
		Stack<Character> stack=new Stack<>();
		//push each character of string into stack and queue simultaneously 
		for(char c: input.toCharArray()) {
			queue.offer(c);
			stack.push(c);
		}
		boolean isPalindrome=true;
		//Compare each character in queue and stack while dequeue and pop.
		while(!queue.isEmpty()) {
			if(queue.poll()!=stack.pop()) {
				isPalindrome=false;
			}
		}
		System.out.println("Input : " + input);
		System.out.println("Is Palindrome? : " + isPalindrome);
		
	}

}
