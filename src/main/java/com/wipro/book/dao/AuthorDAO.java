package com.wipro.book.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;
public class AuthorDAO {
Connection con=DBUtil.getDBConnection();
PreparedStatement ps;
ResultSet rs;
public AuthorBean getAuthor(int authorCode) {
	AuthorBean ab=new AuthorBean();
	try {	
		ps=con.prepareStatement("SELECT * FROM Author_Tbl WHERE Author_code=?");
		ps.setInt(1, authorCode);
		ps.executeUpdate();
		rs=ps.executeQuery();
		while(rs.next()) {
			
            ab.setAuthorCode(rs.getInt(1));
            ab.setAuthorName(rs.getString(2));
            ab.setContactNo(rs.getLong(3));
		}
		
	} catch (SQLException e) {
		e.printStackTrace();
		
	}
	if(ab==null) {
		return null;
	}
	return ab;
}
public AuthorBean getAuthor(String authorName) {
	AuthorBean author=new AuthorBean();
	try {	
		ps=con.prepareStatement("SELECT * FROM Author_Tbl WHERE Author_name=?");
		ps.setString(1, authorName);
		ps.executeUpdate();
		rs=ps.executeQuery();
		while(rs.next()) {
			
            author.setAuthorCode(rs.getInt(1));
            author.setAuthorName(rs.getString(2));
            author.setContactNo(rs.getLong(3));
		}
		
	} catch (SQLException e) {
		e.printStackTrace();
		
	}
	if(author==null) {
		return null;
	}
	return author;
}
}
