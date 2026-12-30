package com.office.library.book.user;

import java.util.List;

import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

//@Service("user.BookService")
@Service
@RequiredArgsConstructor
public class BookService {
	
	final private String CLASS_NAME = "[BookService] ";
	
	final private BookDao bookDao;

	public List<BookDto> searchBookConfirm(BookDto bookDto) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		return bookDao.selectBookBySearch(bookDto.getB_name());
	}

	public BookDto bookDetail(int b_no) {
		System.out.println(CLASS_NAME.concat("bookDetail()"));
				
		return bookDao.selectBookByBNo(b_no);
	}

	public int rentalBookConfirm(int b_no, int u_m_no) {
		System.out.println(CLASS_NAME.concat("rentalBookConfirm()"));
		
		// 1. tbl_rental_book 에 기록 남기기 => insert
		int result = bookDao.insertRentalBook(b_no, u_m_no);
		
		
		// 2. tbl_book 의 b_rental_able 값을 0으로 변경하기 => update
		if (result > 0) {
			result = bookDao.updateBookRentalAble(b_no);
		
			// insert된 기록을 지워야합니다. 가장 최근에 insert된 기록을 원복시키는 방법이 있습니다(AI검색필요)
			/*
			if (result <= 0) {
				
			}
			*/
		}
		
		return result;
	}

}
