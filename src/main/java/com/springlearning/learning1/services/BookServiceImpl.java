package com.springlearning.learning1.services;

import org.springframework.stereotype.Service;

import com.springlearning.learning1.domain.Book;
import com.springlearning.learning1.repositories.BookRepository;

@Service
public class BookServiceImpl implements BookService{
	
	private final BookRepository bookRepository;

	public BookServiceImpl(BookRepository bookRepository) {
		super();
		this.bookRepository = bookRepository;
	}

	@Override
	public Iterable<Book> findAll() {
		return bookRepository.findAll();
	}

}
