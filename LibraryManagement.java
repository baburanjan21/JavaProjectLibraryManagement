package com.library;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		Scanner oc = new Scanner(System.in);
		Library library=new Library();
		while (true) {
			System.out.println("===================");
			System.out.println(" 1 : add a book");
			System.out.println(" 2 : update");
			System.out.println(" 3 : delete");
			System.out.println(" 4 : display all ");
			System.out.println(" 5 : Exit");

			System.out.println(" choose number::!!");
			int choose = oc.nextInt();

			switch (choose) {
			case 1:
				System.out.println("enter book id:");
				int bookid = oc.nextInt();
				oc.nextLine();
				System.out.println("enter title ");
				String title = oc.nextLine();
				System.out.println("enter Author");
				String author = oc.nextLine();
				Book book=new Book(bookid, title, author);
				library.addBook(book);

				break;
			case 2:
				System.out.println("enter book id for update:");
				int id = oc.nextInt();
				oc.nextLine();
				System.out.println("enter title ");
				String newTitle = oc.nextLine();
				System.out.println("enter Author");
				String newAuthor = oc.nextLine();
				library.updateBook(id, newTitle, newAuthor);
				break;
			case 3:
				System.out.println("enter book id for delete:");
				int newid = oc.nextInt();
				library.deleteBook(newid);
				break;
			case 4:
				library.displayAllBooks();
				break;
			case 5:
				System.out.println("thanks you !!!!!!!!!");
				
				System.exit(0);
			default:
				System.out.println("invalid choose!!!");

			}
		}
	}
}
