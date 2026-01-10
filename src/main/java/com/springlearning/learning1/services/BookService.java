package com.springlearning.learning1.services;

import com.springlearning.learning1.domain.Book;

public interface BookService {
	
	Iterable<Book> findAll();

}
