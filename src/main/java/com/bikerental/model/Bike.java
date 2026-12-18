package com.bikerental.model;
import java.math.BigDecimal;
public class Bike {
    private int bikeId; private String brand,model,registrationNumber,description,image,availabilityStatus; private BigDecimal pricePerDay;
    public int getBikeId(){return bikeId;} public void setBikeId(int v){bikeId=v;}
    public String getBrand(){return brand;} public void setBrand(String v){brand=v;}
    public String getModel(){return model;} public void setModel(String v){model=v;}
    public String getRegistrationNumber(){return registrationNumber;} public void setRegistrationNumber(String v){registrationNumber=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getImage(){return image;} public void setImage(String v){image=v;}
    public String getAvailabilityStatus(){return availabilityStatus;} public void setAvailabilityStatus(String v){availabilityStatus=v;}
    public BigDecimal getPricePerDay(){return pricePerDay;} public void setPricePerDay(BigDecimal v){pricePerDay=v;}
}