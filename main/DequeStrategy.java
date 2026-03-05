package com.seveneleven.palindromecheckerapp.main;
import java.util.*;
import java.util.stream.Collectors;
public class DequeStrategy implements PalindromeStrategy{
	
	/**
	 * Implements palindrome validation using Deque
	 * @param input String to validate
	 * @return true if palindrome , else false
	 */
	private long startExecutiontime;
	private long endExecutiontime;
	private long finalExecutiontime;
	
	Deque<Character> deque=new ArrayDeque<>();
	public boolean check(String input) {
		startExecutiontime=System.nanoTime();
		/**
		 * This command first converts the string to int stream and then maps it to 
		 * characters of c , and then using the collectors package , it converts it to list
		 * and finally adds all of it to the deque. 
		 * 
		 */
		deque.addAll(input.chars().mapToObj(c -> (char) c).collect(Collectors.toList()));
		
		while(deque.size() >1) {
			if(deque.removeFirst()!=deque.removeLast()) {
				return false;
			}
		}
		endExecutiontime=System.nanoTime();
		finalExecutiontime=endExecutiontime-startExecutiontime;
		return true;
	}
	public long getFinalExecutiontime() {
		return finalExecutiontime;
	}
	
}