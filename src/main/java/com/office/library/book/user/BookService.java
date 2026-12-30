package com.office.library.book.user;

import java.util.List;

import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

//@Service("user.BookService")
@Service
@RequiredArgsConstructor
public class BookService {
	
	final private BookDao bookDao;

	public List<BookDto> searchBookConfirm(BookDto bookDto) {
		// TODO Auto-generated method stub
		return null;
	}

}
