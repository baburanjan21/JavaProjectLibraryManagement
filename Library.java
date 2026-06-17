
package com.library;

public class Library {
	
	Book[] books=new Book[10];
	int count=0;
	
	//add 
	public void addBook(Book book) {
		System.out.println("adding a book!!!");
		if(count>books.length) {
			System.out.println("Library is full!!!");
			return;
		}else {
			books[count]=book;
			count++;//  0 1, 1,2 2,3    9,10   
			System.out.println("successfully added a book");
		}
	}
	
	public void displayAllBooks() {
		for(int i=0;i<count;i++) {
			books[i].displayBook();
		}
		System.out.println("===================");
	}
	public void updateBook(int bookId,String newTitle,String newAuthor) {
		for(int i=0;i<count;i++) {
			if(books[i].getBookId()==bookId) {
				books[i].setTitle(newTitle);
				books[i].setAuthor(newAuthor);
				System.out.println("updated successfully!!");
				return;
			}
		}
		
	}
	
	public void deleteBook(int id) {
		for(int i=0;i<count;i++) {//  1 index remove { 10 40 40}
			if(books[i].getBookId()==id) {
				for(int j=i;j<count-1;j++) {
					books[j]=books[j+1];
				}
				books[count-1]=null;
				count--;
				return;
			}
		}
		System.out.println("book not found");
		
	}
	
	
	
	

}
