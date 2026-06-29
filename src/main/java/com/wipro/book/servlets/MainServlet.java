package com.wipro.book.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.wipro.book.bean.BookBean;
import com.wipro.book.bean.AuthorBean;
import com.wipro.book.service.Administrator;

@WebServlet("/book")
public class MainServlet extends HttpServlet {
    
    private final Administrator ad = new Administrator();

    public String addBook(HttpServletRequest request) {
        BookBean bookBean = new BookBean();
        bookBean.setIsbn(request.getParameter("isbn"));
        bookBean.setBookName(request.getParameter("bookName"));
        
        String rawType = request.getParameter("bookType");
        if (rawType != null && !rawType.isEmpty()) {
            bookBean.setBookType(rawType.charAt(0));
        }
        
        String authorName = request.getParameter("author");
        AuthorBean authorBean = new AuthorBean();
        authorBean.setAuthorName(authorName);
        bookBean.setAuthor(authorBean);
        
        String rawCost = request.getParameter("cost");
        if (rawCost != null && !rawCost.isEmpty()) {
            bookBean.setCost(Float.parseFloat(rawCost));
        }
        
        return ad.addBook(bookBean);
    }

    public BookBean viewBook(String isbn) {
        return ad.viewBook(isbn);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String operation = request.getParameter("operation");
        PrintWriter out = response.getWriter(); // Initialized but optional based on flow

        if (operation == null) {
            out.print("Missing operation parameter"); 
            return;
        }

        if (operation.equals("AddBooks")) {
            String result = addBook(request);
            if (result.equals("SUCCESS")) {
                RequestDispatcher dispatcher = request.getRequestDispatcher("menu.html");
                dispatcher.forward(request, response);
            } else if (result.equals("FAILURE")) {
                RequestDispatcher dispatch = request.getRequestDispatcher("Failure.html");
                dispatch.forward(request, response);
            } else if (result.equals("INVALID")) {
                RequestDispatcher dispatch = request.getRequestDispatcher("Invalid.html");
                dispatch.forward(request, response);
            }
        } 
        else if (operation.equals("Search")) {
            String isbn = request.getParameter("isbn");
            
            BookBean res = viewBook(isbn);
            if (res == null) {
                RequestDispatcher dispatcher = request.getRequestDispatcher("Invalid.html");
                dispatcher.forward(request, response);
            } else {
                request.setAttribute("book", res); 
                RequestDispatcher dispatcher = request.getRequestDispatcher("View.jsp");
                dispatcher.forward(request, response);
            }
        }
    }
}
