package com.example.book_store.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {
	@GetMapping("/home")
	public String home() {
		return "HomePage";
	}
	
	@GetMapping("/books")
	public String books() {
		return "BooksPage";
	}
	
}