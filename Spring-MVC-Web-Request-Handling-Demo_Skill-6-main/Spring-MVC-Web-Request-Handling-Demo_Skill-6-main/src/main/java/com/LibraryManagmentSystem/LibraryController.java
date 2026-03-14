package com.LibraryManagmentSystem;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/library")
public class LibraryController {
	
	String books[] = {"One shit","Blue Monk","Money Mind","Bottle Cap"};
	
	@GetMapping("/welcome")
//	http://localhost:9091/library/welcome
	public String welcome() {
		return "Welcome to Library";
	}
	
	@GetMapping("/count")
//	http://localhost:9091/library/count
	public int totalBooks() {
		return books.length;
	}
	
	@GetMapping("/price")
//	http://localhost:9091/library/price
	public double bookPrice() {
		return 263.897;
	}
	
	@GetMapping("/books")
//	http://localhost:9091/library/books
	public String[] getBooks() {
		return books;
	}
	
	@GetMapping("/book/{id}")
//	http://localhost:9091/library/book/2
	public String bookName(@PathVariable("id") int bookId) {
		return books[bookId];
	}
	
	@GetMapping("/search")
//	http://localhost:9091/library/search?title=Money Mind
	public String search(@RequestParam("title") String name) {
		for(String book: books) {
			if(book.equals(name)) {
				return "Book found";
			}
		}
		return "Book Not found";
	}
	
	@GetMapping("/author/{name}")
//	http://localhost:9091/library/author/Bhargav
	public String authorName(@PathVariable("name")String author) {
		return "Author name is: "+author;
	}
}
