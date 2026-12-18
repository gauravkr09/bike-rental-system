package com.bikerental.dao;
import com.bikerental.model.User; import com.bikerental.util.DBConnection; import java.sql.*;
public class UserDAO {
 public boolean emailExists(String email)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT user_id FROM users WHERE email=?")){p.setString(1,email);try(ResultSet r=p.executeQuery()){return r.next();}}}
 public boolean register(User u)throws SQLException{String q="INSERT INTO users(full_name,email,phone,password,role) VALUES(?,?,?,?, 'CUSTOMER')";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,u.getFullName());p.setString(2,u.getEmail());p.setString(3,u.getPhone());p.setString(4,u.getPassword());return p.executeUpdate()==1;}}
 public User login(String email)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM users WHERE email=?")){p.setString(1,email);try(ResultSet r=p.executeQuery()){if(!r.next())return null;User u=new User();u.setUserId(r.getInt("user_id"));u.setFullName(r.getString("full_name"));u.setEmail(r.getString("email"));u.setPhone(r.getString("phone"));u.setPassword(r.getString("password"));u.setRole(r.getString("role"));return u;}}}
 public java.util.List<User> findAll()throws SQLException{java.util.List<User> list=new java.util.ArrayList<User>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT user_id,full_name,email,phone,role FROM users ORDER BY created_at DESC");ResultSet r=p.executeQuery()){while(r.next()){User u=new User();u.setUserId(r.getInt(1));u.setFullName(r.getString(2));u.setEmail(r.getString(3));u.setPhone(r.getString(4));u.setRole(r.getString(5));list.add(u);}}return list;}
 public void ensureDefaultAdmin() throws SQLException {
  if (emailExists("admin@bikerental.com")) return;
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO users(full_name,email,phone,password,role) VALUES(?,?,?,?, 'ADMIN')")){
   p.setString(1,"System Administrator");p.setString(2,"admin@bikerental.com");p.setString(3,"9999999999");p.setString(4,com.bikerental.util.PasswordUtil.hash("Admin@123"));p.executeUpdate();
  }
 }

 public int count()throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM users WHERE role='CUSTOMER'");ResultSet r=p.executeQuery()){r.next();return r.getInt(1);}}
}