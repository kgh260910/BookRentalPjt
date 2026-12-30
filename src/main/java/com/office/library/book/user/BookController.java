package com.office.library.book.user;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

//@Controller("user.BookController")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {
	
	final private String CLASS_NAME = "[BookController] ";
	
	final private BookService bookService;
	
	// @Autowired
	/*
	public BookController(BookService bookService) {
		this.bookService = bookService;
	}
	*/
	
	@GetMapping("/searchBookConfirm") 
	public String searchBookConfirm(BookDto bookDto, Model model) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "user/book/search_book";
		
		List<BookDto> bookDtos = 
				bookService.searchBookConfirm(bookDto);
		
		model.addAttribute("bookDtos", bookDtos);
		
		return nextPage;
		
	}

}
