<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.wipro.book.bean.BookBean" %>
    <%@ page import="com.wipro.book.bean.AuthorBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">
<tr>
<th>Title</th>
<th>AuthorName</th></tr>
<%
BookBean book = (BookBean) request.getAttribute("book");
if(book!=null){
%>
<tr>
<td><%=book.getBookName() %></td>
<td><%=book.getAuthor().getAuthorName() %></td>
</tr>
<%} %></table>
</body>
</html>