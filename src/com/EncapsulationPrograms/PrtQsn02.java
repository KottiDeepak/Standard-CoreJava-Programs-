package com.EncapsulationPrograms;

import java.util.Scanner;

public class PrtQsn02 {

	public static void main(String[] args) {
		Account acc = new Account();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter current PIN :");
		int currentPin = sc.nextInt();

		System.out.println("Enter new PIN :");
		int newPin = sc.nextInt();

		acc.changePin(currentPin, newPin);
		sc.close();
	}

	static class Account {
		private int pin = 1234;

		public void changePin(int currentPin, int newPin) {
			if (currentPin == pin) {
				pin = newPin;
				System.out.println("PIN changed successfully.");
			} else {
				System.out.println("Incorrect current PIN. PIN change failed.");
			}
		}
	}
}