package com.rahul.bank;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

@Override
protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {

        String userId =request.getParameter("userId");

        String password =request.getParameter("password");
        try{
                Connection con = DBconnect.getConnection();
                String sql = "SELECT * FROM users WHERE user_id=? AND password=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, userId);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();
                


                if (rs.next()) {
                        Random random = new Random();
                        int otp = 100000+ random.nextInt(900000);
                        HttpSession session = request.getSession();
                        session.setAttribute("generateOTP", String.valueOf(otp));
                        System.out.println("Generated OTP : "+otp);
                        response.sendRedirect("otp.html");

                        response.sendRedirect("otp.jsp");
                        

                } else {
                        response.getWriter().println("\"<h2>Invalid User ID or Password</h2>\"\n");

        }
        rs.close();
        ps.close();
        con.close();
        }catch(Exception e){
                System.out.println("Error"+e.getMessage());
        }
        
        }
}