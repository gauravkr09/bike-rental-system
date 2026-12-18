# Bike Rental Management System

A Maven-based Java 8 / JSP / Servlet / JDBC / MySQL college project, designed for Apache Tomcat 9 and Eclipse Enterprise Java.

## 1. Features

### Customer
- Register with validation and BCrypt password hashing.
- Sign in, browse available bikes, request a booking for an inclusive date range.
- View booking history and cancel eligible pending future bookings.
- Session expires after 30 minutes; logout invalidates the session.

### Administrator
- Dashboard counts for bikes, customers and booking states.
- Add bikes, view fleet, delete bikes when no pending/confirmed booking exists.
- View registered customers and all bookings.
- Update booking status (PENDING, CONFIRMED, REJECTED, COMPLETED, CANCELLED).

### Booking rules
- Rental duration is inclusive: 10 Dec through 13 Dec = 4 days.
- Start date cannot be in the past; end date cannot precede start date; maximum 60 days.
- Booking creation locks the bike row (`SELECT ... FOR UPDATE`) and checks date overlap inside a transaction.
- Pending and confirmed bookings block overlapping dates; cancelled/rejected bookings do not.
- The price is read from the database at booking time, not trusted from the browser.

## 2. Technology stack

Java 8, JSP 2.3, Servlet 4 (`javax.servlet`), JDBC, MySQL 8, Maven WAR, Apache Tomcat 9, Bootstrap 5.3, HTML, CSS and JavaScript. No Jakarta Servlet imports are used.

## 3. Architecture

- `model`: JavaBeans for User, Bike and Booking.
- `dao`: JDBC persistence using PreparedStatement and try-with-resources.
- `controller`: Servlets for authentication, dashboards, bike management and booking workflows.
- `filter`: URL protection for customer and administrator areas.
- `util`: database connection, BCrypt and validation helpers.
- `src/main/webapp`: JSP views, static assets and `WEB-INF/web.xml`.

## 4. Requirements

- JDK 8 or later (set Eclipse project compiler compliance to 1.8).
- Eclipse IDE for Enterprise Java and Web Developers.
- Apache Tomcat 9.x.
- MySQL Server 8.x and MySQL Workbench (optional).
- Maven 3.6+ (Eclipse m2e is sufficient).
- Internet connection when first resolving Maven dependencies and Bootstrap CDN assets.

## 5. Database setup

1. Start MySQL Server.
2. Open MySQL Workbench or a MySQL command prompt.
3. Run the complete script `database/database.sql`.
4. The script creates `bike_rental_db`, all three tables, indexes, foreign keys and three sample bikes. On application startup, `BootstrapListener` creates the default admin with a BCrypt-generated password hash if the admin email does not already exist.
5. Configure the application DB connection:
   - Copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties`.
   - Set `db.username` and `db.password` to your local MySQL account.
   - Do not commit your real `db.properties` credentials to a public repository.

Demo administrator:
- Email: `admin@bikerental.com`
- Password: `Admin@123`

The admin password is hashed by the application at first startup; it is not inserted as plain text in SQL. Change the demo password before any public deployment.

## 6. Import into Eclipse

1. Extract `BikeRentalManagementSystem.zip` to a normal workspace folder.
2. Open Eclipse → **File → Import**.
3. Select **Maven → Existing Maven Projects** → Next.
4. Browse to the extracted `BikeRentalManagementSystem` folder.
5. Select the `pom.xml` project and click Finish.
6. Wait for Maven dependencies to download. If needed, right-click project → Maven → Update Project.
7. If Eclipse does not recognize the web facet: right-click → Properties → Project Facets; enable **Dynamic Web Module 4.0**, **Java 1.8**, and **JavaScript** if available. Select a Tomcat 9 runtime.
8. Confirm `src/main/webapp` is the web content directory and Maven Dependencies appear on the build path.

## 7. Configure Tomcat 9

1. Download and install Apache Tomcat 9.
2. Eclipse → Window → Show View → Servers.
3. Click **No servers are available. Click this link to create a new server**.
4. Choose Apache → Tomcat v9.0 Server; browse to the Tomcat installation directory.
5. Select JRE 8+ and finish.
6. Right-click the server → Add and Remove → add this project.

## 8. Run

1. Confirm MySQL is running and `db.properties` is configured.
2. Right-click project → Run As → Run on Server → choose Tomcat 9.
3. Open `http://localhost:8080/BikeRentalManagementSystem/`.
4. Register a customer account, then log in as Customer.
5. Admin login uses the demo credentials above. Add bikes and manage bookings from the admin dashboard.

Alternative Maven package: from the project root run `mvn clean package`; deploy `target/BikeRentalManagementSystem.war` to Tomcat 9's `webapps` directory. Ensure `db.properties` is included in the packaged classpath.

## 9. Important URL map

- `/` or `/index.jsp` – public landing page
- `/auth/register.jsp`, `/auth/login.jsp` – registration and login views
- `/register`, `/login`, `/logout` – authentication endpoints
- `/customer/dashboard`, `/customer/browse`, `/customer/bookings` – customer workflows
- `/admin/dashboard`, `/admin/bikes`, `/admin/customers`, `/admin/bookings` – admin workflows

## 10. Common errors

| Error | Fix |
|---|---|
| `db.properties missing` | Copy the example file to `src/main/resources/db.properties`, then Maven Update / clean build. |
| `Communications link failure` | Start MySQL; verify host, port 3306 and firewall. |
| `Access denied for user` | Correct username/password and grant database privileges. |
| `Unknown database bike_rental_db` | Run `database/database.sql`. |
| `ClassNotFoundException: com.mysql.cj.jdbc.Driver` | Check Maven Dependencies and run Maven Update Project. |
| `javax.servlet` package missing | Use Tomcat 9 runtime and keep Servlet API as provided Maven dependency. Do not use Tomcat 10+. |
| 404 after deployment | Check context path `/BikeRentalManagementSystem` and ensure project is added to Tomcat. |
| JSP/JSTL tag errors | Ensure JSTL dependency downloaded; Maven Update Project and clean/restart server. |

## 11. Sample test cases

| ID | Test | Expected result |
|---|---|---|
| TC-01 | Register with valid details | Account created; password stored as BCrypt hash |
| TC-02 | Register same email again | Duplicate email message |
| TC-03 | Login with incorrect password | Login rejected |
| TC-04 | Customer opens `/admin/dashboard` | HTTP 403 |
| TC-05 | Admin adds a bike | Bike appears in fleet |
| TC-06 | Customer books 10–13 Dec | Duration is 4 days and amount is daily rate × 4 |
| TC-07 | End date before start date | Validation error |
| TC-08 | Start date in past | Validation error |
| TC-09 | Same bike has overlapping pending/confirmed booking | Second request rejected |
| TC-10 | Same dates after first booking is cancelled | Dates no longer blocked |
| TC-11 | Customer cancels a pending future booking | Status becomes CANCELLED |
| TC-12 | Admin confirms/completes a booking | Status updates |
| TC-13 | Customer logs out and revisits protected URL | Redirected to login |
| TC-14 | Delete bike with active booking | Delete prevented by DAO condition / FK constraints |

## 12. Workflow

Customer: Home → Register → Login → Browse bikes → Select inclusive dates → Submit request → View bookings → Cancel pending future booking if required.

Administrator: Admin login → Dashboard → Add bikes → Review booking requests → Confirm / reject → Mark completed → Review customers and fleet.

## 13. Scope notes

This is a complete learning/demo baseline, not a production rental platform. It intentionally keeps the implementation approachable. For a real deployment, add CSRF tokens, secure cookie flags, HTTPS, rate limiting, audit logs, stronger admin provisioning, server-side image upload validation/storage, pagination, and automated integration tests. The UI loads Bootstrap and demo bike photos from CDNs, so those assets need internet access.





<!-- admin@bikerental.com
Admin@123 -->