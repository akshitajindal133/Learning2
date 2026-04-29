package com.spring.javaconfig;

import org.springframework.stereotype.Component;

//@Component("firststudent")
public class Student {
	public void study() {
		this.book.dispaly();
		System.out.println("student is reading book");}
	private Book book;

	@Override
	public String toString() {
		return "Student [book=" + book + "]";
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public Student(Book book) {
		super();
		this.book = book;
	}
	
	
	
	

}
