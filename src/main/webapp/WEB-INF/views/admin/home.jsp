<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<header>
		<div id="header_wrap">
			<div class="menu">
				<ul>
					<li><a class="user" href="#none">USER HOME</a></li>
					<li><a class="admin" href="#none">ADMIN HOME</a></li>
				</ul>
			</div>
			
			<div class="title">
				<h3>대전 도서관 - 도서 대여 서비스</h3>
			</div>
		</div>
	</header>

	<nav>
		<div id="nav_wrap">
			<div class="menu">
				<ul>
					<li><a href="#none">로그인</a></li>
					<li><a href="#none">회원가입</a></li>
					<li><a href="#none">로그아웃</a></li>
					<li><a href="#none">계정수정</a></li>
					<li><a href="#none">관리자목록</a></li>
					<li><a href="#none">대출도서</a></li>
					<li><a href="#none">전체도서</a></li>
					<li><a href="#none">희망도서(입고처리)</a></li>
					<li><a href="#none">도서등록</a></li>
				</ul>
			</div>
			
			<div class="search">
				<form action="" method="get" name="search_book_form">
					<input type="text" name="b_name" placeholder="Enter the name of the book you are looking for">
					<input type="button" value="search" onclick="searchBookForm();">
				</form>
			</div>
		</div>
	</nav>

	<section>
		<div id="section_wrap">
			<div class="word">
				<h3>ADMIN HOME</h3>
			</div>
		</div>
	</section>

	<footer>
		<div id="footer_wrap">
			<div class="office_info">
				Copyright OFFICE Corp.ALL Rights Reserved.
			</div>
		</div>
	</footer>


</body>
</html>