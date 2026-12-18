package com.bikerental.controller;
import com.bikerental.dao.UserDAO;import com.bikerental.model.User;import com.bikerental.util.PasswordUtil;import javax.servlet.*;import javax.servlet.annotation.WebServlet;import javax.servlet.http.*;import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{
  try{User u=new UserDAO().login(r.getParameter("email"));if(u==null||!PasswordUtil.verify(r.getParameter("password"),u.getPassword()))throw new Exception("Invalid email or password.");
   String requested=r.getParameter("role");if("ADMIN".equals(requested)&&!"ADMIN".equals(u.getRole()))throw new Exception("This account is not an administrator.");
   if("CUSTOMER".equals(requested)&&!"CUSTOMER".equals(u.getRole()))throw new Exception("Please use the administrator login.");
   HttpSession old=r.getSession(false);if(old!=null)old.invalidate();HttpSession session=r.getSession(true);session.setAttribute("user",u);session.setAttribute("userId",u.getUserId());session.setAttribute("role",u.getRole());session.setAttribute("name",u.getFullName());session.setMaxInactiveInterval(30*60);
   s.sendRedirect(r.getContextPath()+("ADMIN".equals(u.getRole())?"/admin/dashboard":"/customer/dashboard"));
  }catch(Exception e){r.setAttribute("error",e.getMessage());r.getRequestDispatcher("/auth/login.jsp").forward(r,s);}
 }
}