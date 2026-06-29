package com.rahul.bank;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/VerifyOTPServlet")
public class VerifyOTPServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

        String enteredOtp = request.getParameter("otp");

        HttpSession session = request.getSession();

        String generatedOtp = (String) session.getAttribute("generatedOTP");

        if(enteredOtp.equals(generatedOtp)) {
            response.sendRedirect("dashboard.jsp");

        } else {
            response.getWriter().println(
                "<h2>Invalid OTP</h2>");

        }
    }
}