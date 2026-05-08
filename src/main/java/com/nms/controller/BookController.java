package com.nms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nms.entity.Book;

@RestController
@RequestMapping("api/book")
public class BookController {
	
	/*
	 * @GetMapping("/{id}") public Book getById(@PathVariable Long id) {
	 * 
	 * return new Book(id, "The Secret","Rhonda  Bryne",5);
	 * 
	 * }
	 */
	
	@GetMapping("/{id}")
	public int getRatingById(@PathVariable Long id) {
		
		Book b1 = new Book(id, "The Secret","Rhonda  Bryne",5);
		return b1.getRating();
		
	}
	@GetMapping
	public List<Book> getAll() {
		return null;
	}

}
