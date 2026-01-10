package com.springlearning.learning1.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.springlearning.learning1.domain.Author;
import com.springlearning.learning1.domain.Book;
import com.springlearning.learning1.domain.Publisher;
import com.springlearning.learning1.repositories.AuthorRepository;
import com.springlearning.learning1.repositories.BookRepository;
import com.springlearning.learning1.repositories.PublisherRepository;

@Component
public class BootstrapData implements CommandLineRunner{
	
	private final AuthorRepository authorRepository;
	private final BookRepository bookRepository;
	private final PublisherRepository publisherRepository;

	public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {
		super();
		this.authorRepository = authorRepository;
		this.bookRepository = bookRepository;
		this.publisherRepository = publisherRepository;
	}

	@Override
	public void run(String... args) throws Exception {
		Author author1 = new Author();
		author1.setFirstName("a1fn");
		author1.setLastName("a1ln");
		
		Book book1 = new Book();
		book1.setTitle("book1");
		book1.setIsbn("123456");
		
		Author author1Saved = authorRepository.save(author1);
		Book book1Saved = bookRepository.save(book1);
		
		Author author2 = new Author();
		author2.setFirstName("a2fn");
		author2.setLastName("a2ln");
		
		Book book2 = new Book();
		book2.setTitle("book2");
		book2.setIsbn("456789");
		
		Author author2Saved = authorRepository.save(author2);
		Book book2Saved = bookRepository.save(book2);
		
		Publisher publisher1 = new Publisher();
		publisher1.setPublisherName("publisher1");
		publisher1.setAddress("p1add1");
		publisher1.setCity("p1city1");
		publisher1.setState("p1state1");
		publisher1.setZip("p1zip1");
		
		Publisher publisher1Saved = publisherRepository.save(publisher1);
		
		book1Saved.setPublisher(publisher1Saved);
		book2Saved.setPublisher(publisher1Saved);
		
		author1Saved.getBooks().add(book1Saved);
		author2Saved.getBooks().add(book2Saved);
		book1Saved.getAuthors().add(author1Saved);
		book2Saved.getAuthors().add(author2Saved);
		
		authorRepository.save(author1Saved);
		authorRepository.save(author2Saved);
		
		bookRepository.save(book1Saved);
		bookRepository.save(book2Saved);
		
		
		System.out.println("in bootstrap");
		System.out.println("author count : "+ authorRepository.count());
		System.out.println("book count : "+ bookRepository.count());
		System.out.println("publisher count : "+publisherRepository.count());
		
	}

	
}
