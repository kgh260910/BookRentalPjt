package com.office.library.book.user;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service("user.BookService")
@RequiredArgsConstructor
public class BookService {
	
	final private BookDao bookDao;

}
