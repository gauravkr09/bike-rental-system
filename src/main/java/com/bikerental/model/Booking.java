package com.bikerental.model;
import java.math.BigDecimal; import java.sql.Date;
public class Booking {
    private int bookingId,userId,bikeId,totalDays; private String customerName,bikeName,bookingStatus; private Date startDate,endDate; private BigDecimal totalAmount;
    public int getBookingId(){return bookingId;} public void setBookingId(int v){bookingId=v;}
    public int getUserId(){return userId;} public void setUserId(int v){userId=v;}
    public int getBikeId(){return bikeId;} public void setBikeId(int v){bikeId=v;}
    public int getTotalDays(){return totalDays;} public void setTotalDays(int v){totalDays=v;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getBikeName(){return bikeName;} public void setBikeName(String v){bikeName=v;}
    public String getBookingStatus(){return bookingStatus;} public void setBookingStatus(String v){bookingStatus=v;}
    public Date getStartDate(){return startDate;} public void setStartDate(Date v){startDate=v;}
    public Date getEndDate(){return endDate;} public void setEndDate(Date v){endDate=v;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
}