package com.tap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Login")
public class Login extends HttpServlet
{
	String url="jdbc:mysql://localhost:3306/food_delivery";
	String dbUn="root";
	String dbPwd="root";
	private String checkEmail="SELECT * FROM CUSTOMER WHERE EMAIL=?";
	private Connection con;
	private PreparedStatement pstmt;
	private ResultSet res;
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException 
	{
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, dbUn, dbPwd);
			pstmt = con.prepareStatement(checkEmail);
			pstmt.setString(1, email);
			res = pstmt.executeQuery();
			if(res.next())
			{
				if(password.equals(res.getString("password")))
				{
					resp.sendRedirect("loginSuccess.html");
				}
				else
				{
					resp.sendRedirect("passwordMismatch.html"); 
				}

			}
			else
			{
				resp.sendRedirect("invalidUser.html");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
		
	}
	
	

}
