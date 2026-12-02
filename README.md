# PayReady – Employee Management & Payroll Implementation Support System

A backend-based, console-driven application developed using Java, Spring Boot, Spring JDBC, and MySQL to manage employee records and support payroll implementation activities.

## Technologies Used

- Java 21
- Spring Boot
- Spring JDBC (JdbcTemplate)
- MySQL 8
- SQL
- Maven
- Eclipse IDE

## Key Features

- **Employee Management:** Perform CRUD operations and search employees by ID or city.
- **Employee Data Migration:** Import employee records from CSV files with duplicate detection and field-level validation.
- **Employee Validation:** Validate employee name, salary, date of joining, address, and pay group.
- **Payroll Readiness:** Identify employees who satisfy the defined payroll validation rules.
- **Pay Group Summary:** Generate employee counts and salary summaries for MONTHLY and WEEKLY pay groups.
- **Payroll Reconciliation:** Compare employee counts and salary totals between source CSV data and payroll-ready database records.
- **Implementation Testing:** Execute validation test scenarios and generate PASS/FAIL reports.

## Project Architecture

The application follows a layered architecture:

- **Model Layer:** Represents employee information.
- **Repository Layer:** Handles database operations using JdbcTemplate.
- **Service Layer:** Contains business logic and validation.
- **Runner Layer:** Provides a menu-driven console interface.

## Database Configuration

1. Create a MySQL database named `payready_db`.
2. Create the `employee` table with the following columns:

| Column | Data Type |
|---|---|
| id | INT PRIMARY KEY |
| name | VARCHAR(100) |
| salary | DECIMAL(10,2) |
| doj | DATE |
| address | VARCHAR(255) |
| pay_group | VARCHAR(20) |

3. Configure your local MySQL connection in `src/main/resources/application.properties`.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/payready_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

**Note:** Replace the placeholders with your local database credentials. Never commit actual passwords to GitHub.

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/SOWMIKA06NALLAPANENI/PayReady.git
```

2. Open the project in Eclipse IDE as an existing Maven project.
3. Configure MySQL credentials in your local `application.properties`.
4. Ensure the MySQL database and employee table are created and sample records are available.
5. Run `PayReady1Application.java` as a Spring Boot application.
6. Follow the console menu to access the available features.

## Project Limitations

- Backend console-based application; no frontend is implemented.
- No REST APIs are implemented.
- Actual salary calculations, deductions, and payslip generation are not included.
- Payroll reconciliation compares pay-group-wise employee counts and aggregate salary totals, not individual employee records.
- CSV migration and reconciliation use sample input files.

## Future Enhancements

- Develop a web-based user interface.
- Implement REST APIs.
- Add individual employee-level reconciliation.
- Improve migration with batch processing and detailed audit logs.
- Extend payroll processing capabilities.

## Author

**Sowmika Nallapaneni**

GitHub: [SOWMIKA06NALLAPANENI](https://github.com/SOWMIKA06NALLAPANENI)
