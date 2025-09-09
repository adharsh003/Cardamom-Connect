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

@WebServlet("/vendorUpload")
public class VendorUpload extends HttpServlet{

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
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response); 
    }
    
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html");
    	PrintWriter out = response.getWriter();
    	
    	 HttpSession session = request.getSession(false);
         String name = (String) session.getAttribute("NAME");
         int vendorId = (int) session.getAttribute("ID");
        
        String cname = request.getParameter("cname");
        String grade = request.getParameter("grade");
 		String quantity = request.getParameter("quantity");
 		String price = request.getParameter("price");
 		String description = request.getParameter("description");
 		if (cname != null && grade != null && quantity != null && price != null && description != null) {
	 		try {
				Class.forName(driver);
				conn = DriverManager.getConnection(url,user,dbpassword);
				String sql = "INSERT INTO products(user_id,name,grade,quantity,price,description) VALUES(?,?,?,?,?,?)";
				
				pst = conn.prepareStatement(sql);
				
				pst.setInt(1, vendorId);
				pst.setString(2, cname);
				pst.setString(3, grade);
				pst.setString(4,quantity);
				pst.setString(5, price);
				pst.setString(6, description);
				
				pst.executeUpdate();
				
				
	 			}catch(Exception e) {
	 				e.printStackTrace();
	 			}
 			}
	    	out.println("<!DOCTYPE html>");
	    	out.println("<html>");
	    	out.println("<head>");
	    	out.println("<title>Vendor Dashboard</title>");
	    	out.println("<link rel='stylesheet' href='css/vendorUpload.css'>");
	    	out.println("<link rel='preconnect' href='https://fonts.googleapis.com'>");
	    	out.println("<link rel='preconnect' href='https://fonts.gstatic.com' crossorigin>");
	    	out.println("<link href='https://fonts.googleapis.com/css2?family=Adamina&display=swap' rel='stylesheet'>");
	    	out.println("</head>");
	    	out.println("<body>");
	    	out.println("<div class='container'>");
	
	    	out.println("<aside class='sidebar'>");
	    	out.println("<div class='profile'>");
	    	out.println("<a href='vendor'>");
	        out.println("<img src='images/profile.jpeg' alt='Profile Picture'>");
	        out.println("<a href='vendor'>");
	    	out.println("<p class='welcome'>Welcome,"+ name + "</p>");
	    	out.println("<a href='#'>Logout</a>");
	    	out.println("</div>");
	
	    	out.println("<nav class='nav-links'>");
	    	out.println("<a href='vendorEdit'>Edit Profile</a>");
	        out.println("<a href='vendorProducts'>Product Details</a>");
	        out.println("<a href='vendorUpload'>Upload Products</a>");
	    	out.println("<a href='#'>View Invoice</a>");
	    	out.println("</nav>");
	    	out.println("</aside>");
	
	    	out.println("<main class='content'>");
	    	out.println("<h2>Upload</h2>");
	    	out.println("<form method = 'post' action = 'vendorUpload' >");
	    	out.println("<div class='details-box'>");
	    	
	    	out.println("<input type='text' name = 'cname' id = 'cname' placeholder='Name'>");
	    	out.println("<input name ='grade' id ='grade' type='text' placeholder='Grade'>");
	    	out.println("<input type='text' name = 'quantity' id = 'quantity' placeholder='Quantity'>");
	    	out.println("<input type='text' name ='price' id = 'price' placeholder='Price'>");
	    	out.println("<input type='text' name = 'description' id = 'description' placeholder='Description'>");
	    	out.println("<input id='submit' class='submit' type='submit' value='Upload'>");
	    	out.println("</div>");
	    	out.println("</form>");
	    	out.println("</main>");
	
	    	out.println("</div>");
	    	out.println("</body>");
	    	out.println("</html>");
	    		

    }

}
