package com.rahul;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/StudentRegistration")
public class StudentRegistration extends HttpServlet {
	
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			// Accept the data
		
		String firstName = request.getParameter("firstName");
		String lastName  = request.getParameter("lastName");
		int userAge      = Integer.parseInt(request.getParameter("age"));
		String userCity  = request.getParameter("city");
		String userEmail = request.getParameter("email");
		String userPassword = request.getParameter("password");

		String DBURL = "jdbc:mysql://localhost:3306/student";
		String DBUSERNAME = "root";
		String DBPASSWORD = "root";

		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    Connection con = DriverManager.getConnection(DBURL, DBUSERNAME, DBPASSWORD);

		    String sql = "insert into usersinformation (firstName, lastName, age, city, email, password) " +
		             "VALUES (?, ?, ?, ?, ?, ?)";

		    PreparedStatement pstmt = con.prepareStatement(sql);

		    pstmt.setString(1, firstName);
		    pstmt.setString(2, lastName);
		    pstmt.setInt(3, userAge);
		    pstmt.setString(4, userCity);
		    pstmt.setString(5, userEmail);
		    pstmt.setString(6, userPassword);

		    int rowsAffected = pstmt.executeUpdate();

		    if (rowsAffected > 0) {
		        System.out.println("Data inserted successfully...");
		    } else {
		        System.out.println("Data insertion failed...");
		    }

            pstmt.close();
            con.close();

		} catch (Exception e) {
		    e.printStackTrace();
		}
		
	}

}
