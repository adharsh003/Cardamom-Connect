package com.cardamomconnect;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Signup")
public class SignupServlet extends HttpServlet {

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
	
	
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException,IOException{
		
		String full_name = request.getParameter("full_name");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String address = request.getParameter("address");
		String pincode = request.getParameter("pincode");
		String password = request.getParameter("password");
		String userType = request.getParameter("usertype");
		
		
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url,user,dbpassword);
			String sql = "INSERT INTO users (full_name,email,phone_number,address,pincode,password,user_type)"
						+ "VALUES(?,?,?,?,?,?,?)";	
			pst = con.prepareStatement(sql);
			pst.setString(1, full_name);
			pst.setString(2, email);
			pst.setString(3, phone);
			pst.setString(4, address);
			pst.setString(5, pincode);
			pst.setString(6, password);
			pst.setString(7, userType);
			
			pst.executeUpdate();
			
			
			
			}catch(Exception e) {
				e.printStackTrace();
			}
	}

}
