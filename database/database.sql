CREATE DATABASE IF NOT EXISTS bike_rental_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bike_rental_db;

CREATE TABLE IF NOT EXISTS users (
 user_id INT AUTO_INCREMENT PRIMARY KEY,
 full_name VARCHAR(100) NOT NULL,
 email VARCHAR(150) NOT NULL UNIQUE,
 phone VARCHAR(20) NOT NULL,
 password VARCHAR(60) NOT NULL,
 role ENUM('CUSTOMER','ADMIN') NOT NULL DEFAULT 'CUSTOMER',
 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 INDEX idx_users_role(role)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS bikes (
 bike_id INT AUTO_INCREMENT PRIMARY KEY,
 brand VARCHAR(80) NOT NULL,
 model VARCHAR(100) NOT NULL,
 registration_number VARCHAR(30) NOT NULL UNIQUE,
 description TEXT,
 price_per_day DECIMAL(10,2) NOT NULL,
 image VARCHAR(500),
 availability_status ENUM('AVAILABLE','UNAVAILABLE','MAINTENANCE') NOT NULL DEFAULT 'AVAILABLE',
 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 INDEX idx_bikes_status(availability_status)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS bookings (
 booking_id INT AUTO_INCREMENT PRIMARY KEY,
 user_id INT NOT NULL,
 bike_id INT NOT NULL,
 start_date DATE NOT NULL,
 end_date DATE NOT NULL,
 total_days INT NOT NULL,
 total_amount DECIMAL(12,2) NOT NULL,
 booking_status ENUM('PENDING','CONFIRMED','REJECTED','COMPLETED','CANCELLED') NOT NULL DEFAULT 'PENDING',
 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 CONSTRAINT fk_booking_user FOREIGN KEY(user_id) REFERENCES users(user_id),
 CONSTRAINT fk_booking_bike FOREIGN KEY(bike_id) REFERENCES bikes(bike_id),
 CONSTRAINT chk_booking_dates CHECK(end_date >= start_date),
 INDEX idx_booking_bike_dates(bike_id,start_date,end_date,booking_status),
 INDEX idx_booking_user(user_id,created_at),
 INDEX idx_booking_status(booking_status)
) ENGINE=InnoDB;

-- The application creates the demo administrator on first startup using BCrypt.
-- Demo credentials: admin@bikerental.com / Admin@123

INSERT INTO bikes(brand,model,registration_number,description,price_per_day,image,availability_status)
SELECT 'Royal Enfield','Classic 350','MH12AB1001','Comfortable retro roadster for city rides and weekend trips.',1200,'https://images.unsplash.com/photo-1558981806-ec527fa84c39?auto=format&fit=crop&w=900&q=80','AVAILABLE'
WHERE NOT EXISTS(SELECT 1 FROM bikes WHERE registration_number='MH12AB1001');
INSERT INTO bikes(brand,model,registration_number,description,price_per_day,image,availability_status)
SELECT 'KTM','Duke 200','MH12CD2002','Agile street bike with a sporty riding position.',1000,'https://images.unsplash.com/photo-1568772585407-9361f9bf3a87?auto=format&fit=crop&w=900&q=80','AVAILABLE'
WHERE NOT EXISTS(SELECT 1 FROM bikes WHERE registration_number='MH12CD2002');
INSERT INTO bikes(brand,model,registration_number,description,price_per_day,image,availability_status)
SELECT 'Yamaha','FZ-S','MH12EF3003','Practical and efficient commuter for everyday exploration.',700,'https://images.unsplash.com/photo-1558981403-c5f9899a28bc?auto=format&fit=crop&w=900&q=80','AVAILABLE'
WHERE NOT EXISTS(SELECT 1 FROM bikes WHERE registration_number='MH12EF3003');
