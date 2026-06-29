package com.wipro.book.dao;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.bean.AuthorBean;
public class BookDAO {
	Connection con=DBUtil.getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
	AuthorDAO authorDAO=new AuthorDAO();
public BookBean fetchBook(String isbn) {
	BookBean bb=new BookBean();
	try {
		ps=con.prepareStatement("SELECT * FROM  Book_Tbl WHERE ISBN=?");
		ps.setString(1,isbn);
		ps.executeUpdate();
		rs=ps.executeQuery();
		while(rs.next()) {
			bb.setIsbn(rs.getString(1));
			bb.setBookName(rs.getString(2));
			bb.setBookType(rs.getString(3).charAt(0));
			AuthorBean author=authorDAO.getAuthor(rs.getInt(4));
			bb.setAuthor(author);
			bb.setCost(rs.getFloat(5));
			
		}
	} catch (SQLException e) {
		e.printStackTrace();
	}
	if(bb==null) {
	return null;
	}
	return bb;
}
public int createBook(BookBean bookBean) {
	
	try {
	ps=con.prepareStatement("INSERT INTO Book_Tbl VALUES(?,?,?,?,?)");
	ps.setString(1,bookBean.getIsbn());
	ps.setString(2,bookBean.getBookName());
	ps.setString(3, String.valueOf(bookBean.getBookType()));
	AuthorBean authorBean=bookBean.getAuthor();
	AuthorBean author=authorDAO.getAuthor(authorBean.getAuthorName());
	if(author!=null) {
	ps.setInt(4,author.getAuthorCode());
	}
	else {
		System.out.print("Author not found!");
		return 0;
	}
	ps.setFloat(5, bookBean.getCost());
	
	ps.executeUpdate();
	con.commit();
	}catch(SQLException e) {
		e.printStackTrace();
		return 0;
	}
	return 1;
}
}
