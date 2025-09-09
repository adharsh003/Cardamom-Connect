package com.cardamomconnect;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	final String driver = "com.mysql.cj.jdbc.Driver";
	final String url = "jdbc:mysql://localhost:3306/cardmom_connect";
	final String user = "root";
	final String dbpassword = "Liverpool#2025";

	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;
	
	int id;
	String userRole ="";
	String fullName ="";
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException,IOException{
		
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, user, dbpassword);
			
			String email = request.getParameter("email");
			String password=request.getParameter("password");
			
			pst = con.prepareStatement("SELECT user_id,user_type,full_name FROM users WHERE email = ? and password =?");
			pst.setString(1, email);
			pst.setString(2, password);
			
			System.out.println("Email entered: '" + email + "'");
			System.out.println("Password entered: '" + password + "'");
			
			rs = pst.executeQuery();
			while(rs.next()) {
				id = rs.getInt(1);
				userRole = rs.getString(2);
				fullName = rs.getString(3);
			}
			
			HttpSession session=request.getSession();			
			session.setAttribute("ID",id);
			session.setAttribute("NAME",fullName);
			
			if(userRole.equals("Admin")){	
				response.sendRedirect("admin");
			}else if(userRole.equals("vendor")) {
				response.sendRedirect("vendor");
			}else if(userRole.equals("customer")) {
				response.sendRedirect("customer");
			}else {
				response.sendRedirect("noUser");
			}
			

			
		} catch (IOException | SQLException | ClassNotFoundException ex) {
			ex.printStackTrace();
		}
		
	}

}
