package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyHobbiesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=utf-8;");
		PrintWriter out = response.getWriter();
		String[] hobbies = request.getParameterValues("hobbies");
//		
//		for(String hobby : hobbies) {
//			out.print("<p>취미 : " + hobby + "</p>");
//		}
		
		
		for(int i = 0; i < hobbies.length; i++) {
			out.print(hobbies[i]);
		}
		out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
