package com.wipro.book.service;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;
public class Administrator {
	BookDAO bookDAO=new BookDAO();
public String addBook(BookBean bookBean) {
	if(bookBean!=null && bookBean.getBookName()!=null && !bookBean.getBookName().isEmpty()
			&& bookBean.getIsbn()!=null && !bookBean.getIsbn().isEmpty() && bookBean.getBookType()!=' '
			&& ( bookBean.getBookType()=='G'|| bookBean.getBookType()=='T') && bookBean.getCost()!=0 
			&& bookBean.getAuthor().getAuthorName()!=null && !bookBean.getAuthor().getAuthorName().isEmpty()) {
		
		int res=bookDAO.createBook(bookBean);
		if(res!=0) 
		return "SUCCESS";
		else {
			return "INVALID";
		}
	}
	
	return "FAILURE";
}
public BookBean viewBook(String isbn) {
	BookBean result=bookDAO.fetchBook(isbn);
	return result;
}
}
