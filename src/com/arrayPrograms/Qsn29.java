package com.arrayPrograms;

import java.util.Scanner;

public class Qsn29 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size : ");
		int size = sc.nextInt();
		int[] a = new int[size];

		System.out.println("Enter array element one by one : ");
		for (int i = 0; i <= a.length - 1; i++) {

			a[i] = sc.nextInt();
		}
		for (int i = 0; i <= a.length - 1; i++) {

			for (int j = i; j <= a.length - 1; j++) {

				System.out.print(i + "," + j + " = ");
				for (int m = i; m <= j; m++) {
					System.out.print(a[m] + " ");
				}
				System.out.println();
			}
		}
	}
}
