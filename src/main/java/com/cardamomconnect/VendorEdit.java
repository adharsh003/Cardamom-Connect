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

@WebServlet("/vendorEdit")
public class VendorEdit extends HttpServlet {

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

        HttpSession session = request.getSession(false);
        String name = (String) session.getAttribute("NAME");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("  <title>Vendor Dashboard</title>");
        out.println("  <link rel='stylesheet' href='css/vendorEdit.css'>");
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
        out.println("        <p class='welcome'>Welcome," + name + "</p>");
        out.println("        <a href='#'>Logout</a>");
        out.println("      </div>");
        out.println("      <nav class='nav-links'>");
        out.println("        <a href='vendorEdit'>Edit Profile</a>");
        out.println("        <a href='vendorProducts'>Product Details</a>");
        out.println("        <a href='vendorUpload'>Upload Products</a>");
        out.println("        <a href='#'>View Invoice</a>");
        out.println("      </nav>");
        out.println("    </aside>");
        out.println("    <main class='content'>");
        out.println("      <h2>Edit Profile</h2>");
        out.println("      <div class='details-box'>");
        out.println("        <form method='post' action='vendorEdit'>");
        out.println("          <input type='text' name='full_name' placeholder='Name'><br>");
        out.println("          <input type='text' name='email' placeholder='Email'><br>");
        out.println("          <input type='text' name='phone' placeholder='Phone Number'><br>");
        out.println("          <input type='text' name='address' placeholder='Address'><br>");
        out.println("          <input type='text' name='pincode' placeholder='Pincode'><br>");
        out.println("          <input id='submit' type='submit' value='Save'>");
        out.println("        </form>");
        out.println("      </div>");
        out.println("    </main>");
        out.println("  </div>");
        out.println("</body>");
        out.println("</html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String newName = request.getParameter("full_name");
        String newEmail = request.getParameter("email");
        String newPhone = request.getParameter("phone");
        String newAddress = request.getParameter("address");
        String newPincode = request.getParameter("pincode");

        HttpSession session = request.getSession(false);
        int vendorId = (int) session.getAttribute("ID");

        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, dbpassword);

            String selectSQL = "SELECT full_name, email, phone_number, address, pincode FROM users WHERE user_id=?";
            pst = conn.prepareStatement(selectSQL);
            pst.setInt(1, vendorId);
            rs = pst.executeQuery();

            if (rs.next()) {
                if (newName == null || newName.trim().isEmpty()) newName = rs.getString("full_name");
                if (newEmail == null || newEmail.trim().isEmpty()) newEmail = rs.getString("email");
                if (newPhone == null || newPhone.trim().isEmpty()) newPhone = rs.getString("phone_number");
                if (newAddress == null || newAddress.trim().isEmpty()) newAddress = rs.getString("address");
                if (newPincode == null || newPincode.trim().isEmpty()) newPincode = rs.getString("pincode");
            }

            String updateSQL = "UPDATE users SET full_name=?, email=?, phone_number=?, address=?, pincode=? WHERE user_id=?";
            pst = conn.prepareStatement(updateSQL);
            pst.setString(1, newName);
            pst.setString(2, newEmail);
            pst.setString(3, newPhone);
            pst.setString(4, newAddress);
            pst.setString(5, newPincode);
            pst.setInt(6, vendorId);
            pst.executeUpdate();

            session.setAttribute("NAME", newName);
            response.sendRedirect("vendor");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
