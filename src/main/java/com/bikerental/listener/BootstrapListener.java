package com.bikerental.listener;
import com.bikerental.dao.UserDAO;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
@WebListener
public class BootstrapListener implements ServletContextListener {
 public void contextInitialized(ServletContextEvent event) {
  try { new UserDAO().ensureDefaultAdmin(); event.getServletContext().log("Bike Rental application initialized; default admin checked."); }
  catch(Exception e) { event.getServletContext().log("Bike Rental startup database check failed. Verify db.properties and database.sql.",e); }
 }
 public void contextDestroyed(ServletContextEvent event) {}
}
