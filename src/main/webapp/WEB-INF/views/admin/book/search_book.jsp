<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"/>

<link href="<c:url value='/resources/css/admin/search_book.css' />" rel="stylesheet" type="text/css">  

<jsp:include page="../include/register_book_form_js.jsp"/>

</head>
<body>

	<jsp:include page="../../include/header.jsp"/>

	<jsp:include page="../include/nav.jsp"/>

	<section>
		<div id="section_wrap">
			<div class="word">
				<h3>BOOK SEARCH RESULT</h3>
			</div>
			
			<div class="book_list">
				<table>
					<thead>
						<tr>
							<th>도서명</th>
							<th>저자</th>
							<th>발행처</th>
							<th>발행연도</th>
							<th>ISBN</th>
							<th>청구기호</th>
							<th>대출가능</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="item" items="${bookDtos}">
							<tr>
								<td>${item.b_name}</td>
								<td>${item.b_author}</td>
								<td>${item.b_publisher}</td>
								<td>${item.b_publish_year}</td>
								<td>${item.b_isbn}</td>
								<td>${item.b_call_number}</td>
								<td>${item.b_rental_able}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
			
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"/>

</body>
</html>