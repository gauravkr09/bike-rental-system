package com.bikerental.controller;
import com.bikerental.dao.UserDAO;import com.bikerental.model.User;import com.bikerental.util.*;import javax.servlet.*;import javax.servlet.annotation.WebServlet;import javax.servlet.http.*;import java.io.IOException;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{
  String name=r.getParameter("fullName"),email=r.getParameter("email"),phone=r.getParameter("phone"),pw=r.getParameter("password"),confirm=r.getParameter("confirmPassword");
  try{if(name==null||name.trim().length()<2||!ValidationUtil.email(email)||!ValidationUtil.phone(phone)||pw==null||pw.length()<8||!pw.equals(confirm))throw new IllegalArgumentException("Check your details. Password must be at least 8 characters and match confirmation.");
   UserDAO dao=new UserDAO();if(dao.emailExists(email))throw new IllegalArgumentException("An account with this email already exists.");
   User u=new User();u.setFullName(name.trim());u.setEmail(email.trim().toLowerCase());u.setPhone(phone);u.setPassword(PasswordUtil.hash(pw));dao.register(u);
   r.getSession().setAttribute("flash","Registration successful. Please log in.");s.sendRedirect(r.getContextPath()+"/auth/login.jsp");
  }catch(Exception e){r.setAttribute("error",e.getMessage());r.getRequestDispatcher("/auth/register.jsp").forward(r,s);}
 }
}