package com.bikerental.filter;
import javax.servlet.*;import javax.servlet.annotation.WebFilter;import javax.servlet.http.*;import java.io.IOException;
@WebFilter(urlPatterns={"/customer/*","/admin/*"})
public class AuthFilter implements Filter {
 public void init(FilterConfig c){} public void destroy(){}
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException{
  HttpServletRequest r=(HttpServletRequest)req;HttpServletResponse s=(HttpServletResponse)res;HttpSession session=r.getSession(false);
  Object user=session==null?null:session.getAttribute("user");String role=session==null?null:(String)session.getAttribute("role");
  if(user==null){s.sendRedirect(r.getContextPath()+"/auth/login.jsp");return;}
  if(r.getRequestURI().contains("/admin/")&&!"ADMIN".equals(role)){s.sendError(403,"Administrator access required.");return;}
  if(r.getRequestURI().contains("/customer/")&&!"CUSTOMER".equals(role)){s.sendError(403,"Customer access required.");return;}
  chain.doFilter(req,res);
 }
}