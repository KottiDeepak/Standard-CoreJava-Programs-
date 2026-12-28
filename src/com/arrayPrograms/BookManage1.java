package com.arrayPrograms;

import java.util.Scanner;

public class BookManage1 {
	static Book[] a;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of Books :");
		int size = sc.nextInt();
		sc.nextLine();
		a = new Book[size];

		for (int i = 0; i < a.length; i++) {
			System.out.println("Enter Author Name, Book Title, Price, Published Year of book : " + (i + 1));
			String authorName = sc.nextLine();
			String title = sc.nextLine();
			double price = sc.nextDouble();
			int publishedYear = sc.nextInt();
			sc.nextLine();

			a[i] = new Book(authorName, title, price, publishedYear);
		}

		System.out.println("========================");
		System.out.println("Enter 1 for getting details of the books by author name.");
		System.out.println("Enter 2 for getting details of the books published after a year.");
		System.out.println("Enter 3 for average price of the book.");
		System.out.println("========================");
		System.out.println("Enter your choice : ");
		int choice = sc.nextInt();
		sc.nextLine();

		switch (choice) {
		case 1 -> {
			System.out.println("Enter author name : ");
			booksByAuthor(sc.nextLine());
		}
		case 2 -> {
			System.out.println("Enter a year : ");
			booksAfterYear(sc.nextInt());
		}
		case 3 -> averagePrice();
		default -> System.out.println("Enter valid choice.");
		}
		sc.close();
	}

	static void booksByAuthor(String authorName) {
		for (Book b : a) {
			if (authorName.equalsIgnoreCase(b.authorName)) {
				b.displayDetails();
			}
		}
	}

	static void booksAfterYear(int year) {
		for (Book b : a) {
			if (b.publishedYear > year) {
				b.displayDetails();
			}
		}
	}

	static void averagePrice() {
		double sum = 0;
		for (Book b : a) {
			sum += b.price;
		}
		System.out.println("Average price = " + (sum / a.length));
	}

	static class Book {
		String authorName;
		String title;
		double price;
		int publishedYear;

		Book(String authorName, String title, double price, int publishedYear) {
			this.authorName = authorName;
			this.title = title;
			this.price = price;
			this.publishedYear = publishedYear;
		}

		void displayDetails() {
			System.out.println("Title : " + title);
			System.out.println("Author Name : " + authorName);
			System.out.println("Price : " + price);
			System.out.println("Published year : " + publishedYear);
			System.out.println("========================");
		}
	}
}