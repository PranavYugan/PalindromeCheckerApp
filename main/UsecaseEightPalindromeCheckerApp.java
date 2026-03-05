package com.seveneleven.palindromecheckerapp.main;
import java.util.*;
/**
 * MAIN CLASS
 * 
 * Use Case 8 : Linked List Based Palindrome Checker
 * 
 * Description:
 * This class checks whether a string is a palindrome
 * using a LinkedList.
 * 
 * Characters are added to the list and then comapred by
 * removing elements from both ends.
 * 
 * @author Developer
 * @version 8.0
 * 
 * 
 */
public class UsecaseEightPalindromeCheckerApp {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		LinkedList<Character> list=new LinkedList<>();
		for(char c:input.toCharArray()) {
			list.add(c);
		}
		boolean isPalindrome=true;
		while(list.size()>1) {
			if(list.removeFirst()!=list.removeLast()) {
				isPalindrome=false;
			}
		}
		
		System.out.println("Input : " + input);
		System.out.println("Is Palindrome ? : " + isPalindrome);
		
		
	}
}
