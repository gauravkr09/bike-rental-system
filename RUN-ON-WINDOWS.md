# Run Bike Rental Management System on Windows (Eclipse + Tomcat 9)

## Requirements
- JDK 8 or later (Java compiler compliance is set to 1.8)
- Eclipse IDE for Enterprise Java and Web Developers with Maven (m2e)
- Apache Tomcat 9.x (do not use Tomcat 10/11; this project uses `javax.servlet`)
- MySQL Server 8.x

## 1. Create the database
1. Start MySQL Server.
2. Open MySQL Workbench and connect to your local server.
3. Open `database/database.sql` from this project.
4. Execute the entire script. It creates `bike_rental_db` and the required tables/sample bikes.

## 2. Configure the database connection
1. In `src/main/resources`, copy `db.properties.example`.
2. Rename the copy to exactly `db.properties` (not `db.properties.txt`).
3. Edit it and enter your local MySQL username/password:

```properties
db.url=jdbc:mysql://localhost:3306/bike_rental_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

Keep your real `db.properties` private. It is excluded from Git by `.gitignore`.

## 3. Import into Eclipse
1. Extract this ZIP to a normal folder, for example `E:\\Full-Stack-Development\\BikeRentalManagementSystem`.
2. In Eclipse choose **File > Import > Maven > Existing Maven Projects**.
3. Select the extracted `BikeRentalManagementSystem` folder and ensure `pom.xml` is selected.
4. Click **Finish** and wait for Maven dependencies to resolve.
5. If needed, right-click the project > **Maven > Update Project**.
6. Set **Project > Properties > Java Compiler** to compliance **1.8**. Use an installed JDK 8+.

## 4. Add Tomcat 9
1. In Eclipse open **Window > Show View > Servers**.
2. Create a new server: **Apache > Tomcat v9.0 Server**.
3. Select your Tomcat 9 installation and a JDK/JRE 8+.
4. Right-click the server > **Add and Remove** > add `BikeRentalManagementSystem`.

## 5. Start the application
1. Confirm MySQL is running and `db.properties` is configured.
2. Start Tomcat from the Servers view, or right-click the project > **Run As > Run on Server**.
3. Visit: http://localhost:8080/BikeRentalManagementSystem/
4. Register a customer account to test customer features.

Demo administrator:
- Email: `admin@bikerental.com`
- Password: `Admin@123`

The default administrator is created/checked by the application at startup. If the database is unavailable, check the Eclipse/Tomcat console and verify the database setup and credentials.

## 6. Build a WAR without Eclipse (optional)
From the project root in Command Prompt or PowerShell:

```powershell
mvn clean package
```

The WAR is created at `target/BikeRentalManagementSystem.war`. Copy it to Tomcat 9's `webapps` folder and start Tomcat. Ensure `db.properties` is present in the packaged classpath before building.

## Troubleshooting
- **`db.properties missing`**: copy the example file and rename it exactly `db.properties`.
- **Communications link failure**: start MySQL; check host/port `3306`.
- **Access denied**: correct `db.username` and `db.password`.
- **Unknown database**: execute `database/database.sql`.
- **`javax.servlet` missing / servlet API errors**: use Tomcat 9, not Tomcat 10/11; update Maven project.
- **404**: confirm the project is added to Tomcat and the context path is `/BikeRentalManagementSystem`.
