package com.cardamomconnect;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/vendor")
public class VendorServlet extends HttpServlet {
	
	/**
	 * 
	 */

    private static final long serialVersionUID = 1L;
    
    final String driver = "com.mysql.cj.jdbc.Driver";
	final String url = "jdbc:mysql://localhost:3306/cardmom_connect";
	final String user = "root";
	final String dbpassword = "Liverpool#2025";
	
	Connection conn = null;
	PreparedStatement pst = null;
	ResultSet rs = null;

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
       response.setContentType("text/html");
       PrintWriter out = response.getWriter();
       
       String name = "";
       String email ="";
       String phone = "";
       String address = "";
       String pincode = "";
       
       
       try {
    	   Class.forName(driver);
    	   conn = DriverManager.getConnection(url, user, dbpassword);
    	   
    	   HttpSession session = request.getSession(false);
    	   int vendorId = (int)session.getAttribute("ID");
    	   
    	   pst = conn.prepareStatement("SELECT full_name, email,phone_number,address,pincode FROM users where user_id = ?");
    	   pst.setInt(1,vendorId);
    	   
    	   rs = pst.executeQuery();
    	   
    	   while(rs.next()) {
    		   name = rs.getString("full_name");
    		   email = rs.getString("email");
    		   phone = rs.getString("phone_number");
    		   address = rs.getString("address");
    		   pincode = rs.getString("pincode");
    		   
    	   }
    	   
       }catch(Exception e) {
    	   e.printStackTrace();
       }
       
       out.println("<!DOCTYPE html>");
       out.println("<html>");
       out.println("<head>");
       out.println("  <title>Vendor Dashboard</title>");
       out.println("  <link rel='stylesheet' href='css/vendorHome.css'>");
       out.println("  <link rel='preconnect' href='https://fonts.googleapis.com'>");
       out.println("  <link rel='preconnect' href='https://fonts.gstatic.com' crossorigin>");
       out.println("  <link href='https://fonts.googleapis.com/css2?family=Adamina&display=swap' rel='stylesheet'>");
       out.println("</head>");
       out.println("<body>");
       out.println("  <div class='container'>");
       out.println("    <aside class='sidebar'>");
       out.println("      <div class='profile'>");
       out.println(" 		<a href='vendor'>");
       out.println("        <img src='images/profile.jpeg' alt='Profile Picture'>");
       out.println(" 		<a href='vendor'>");
       out.println("        <p class='welcome'>Welcome, "+name+"</p>");
       out.println("        <a href='home.html'>Logout</a>");
       out.println("      </div>");
       out.println("      <nav class='nav-links'>");
       out.println("        <a href='vendorEdit'>Edit Profile</a>");
       out.println("        <a href='vendorProducts'>Product Details</a>");
       out.println("        <a href='vendorUpload'>Upload Products</a>");
       out.println("        <a href='#'>View Invoice</a>");
       out.println("      </nav>");
       out.println("    </aside>");

       //================================================================================================
       out.println("    <main class='content'>");
       out.println("      <h2>Dashboard</h2>");
       out.println("      <div class='details-box'>");
       out.println("        <p><strong>Name:</strong>   " + name + "</p>");
       out.println("        <p><strong>Email:</strong>   " + email + "</p>");
       out.println("        <p><strong>Phone:</strong>   " + phone + "</p>");
       out.println("        <p><strong>Address:</strong>   "+ address + "</p>");
       out.println("        <p><strong>Pincode:</strong>   " + pincode +" </p>");
       out.println("      </div>");
       out.println("    </main>");

       out.println("  </div>");
       out.println("</body>");
       out.println("</html>");
   }
       
}
