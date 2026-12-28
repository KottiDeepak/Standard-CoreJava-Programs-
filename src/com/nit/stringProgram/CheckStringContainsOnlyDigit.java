//incomplete.
package com.nit.stringProgram;

import java.util.Scanner;

public class CheckStringContainsOnlyDigit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String : ");
		String s = sc.nextLine();

		boolean found = true;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if ((ch >= '0' && ch <= '9')) {
				found = false;
				break;
			}
		}
			
			if (found) {
				System.out.println("String Not Contains Digit");
			} 
			else {
				System.out.println("String Contains Digit");
			}

	}
}
