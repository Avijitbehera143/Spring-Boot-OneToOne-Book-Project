package com.SpringBoot.RestApi.BootRestBook.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.SpringBoot.RestApi.BootRestBook.Entity.Book;

@Component
public class BookService {
	
	private static List<Book> list=new ArrayList<>();
	
	static {
		list.add(new Book(101,"Java Reference Book","Jemes Gosling"));
		list.add(new Book(102,"Python Reference Book","Guido Van Rossum"));
		list.add(new Book(103,"C Reference Book","Dennish Reiche"));
	}
	//Get All Book
	public List<Book> getAllBooks()
	{
		return list;
	}
	
	//get single book by id
	public Book getBookById(int id)
	{
		Book book=null;
		book=list.stream().filter(e->e.getId()==id).findFirst().get();
		return book;
	}
	
	//add new book handler books
	public Book addBook(Book b)
	{
		list.add(b);
		return b;
	}
	
	//Delete Book by Id
	public void deleteBook(int bid)
	{
		list=list.stream().filter(book->book.getId()!=bid).collect(Collectors.toList());
	}
	
	//Update the Book 
	public void updateBook(Book book,int bookId)
	{
		list=list.stream().map(b->{
			if(b.getId()==bookId)
			{
				b.setTitle(book.getTitle());
				b.setAuthor(b.getAuthor());
			}
			return b;
		}).collect(Collectors.toList());
	}

}
