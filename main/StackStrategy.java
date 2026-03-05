package com.seveneleven.palindromecheckerapp.main;
import java.util.*;
public class StackStrategy implements PalindromeStrategy{
	/**
	 * Implements palindrome validation using stack
	 * @param input String to validate
	 * @return true if palindrome else false
	 */
	private long startExecutiontime;
	private long endExecutiontime;
	private long finalExecutiontime;
	public boolean check(String input) {
		startExecutiontime=System.nanoTime();
		Stack<Character> stack=new Stack<>();
		
		for(char c:input.toCharArray()) {
			stack.push(c);
		}
		
		for(char c:input.toCharArray()) {
			if(c!=stack.pop()) {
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