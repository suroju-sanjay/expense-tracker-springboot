# Expense Tracker – Spring Boot REST API

## 📌 Project Overview
The Expense Tracker is a backend application developed using Java and Spring Boot. It helps users manage their daily expenses by providing REST APIs to create, retrieve, update, and delete expense records.

The project demonstrates CRUD operations, REST API development, database connectivity, and layered architecture using Spring Boot.

## 🚀 Features
- Add new expense records.
- Retrieve expense details using Expense ID.
- Update existing expense information.
- Delete expense records.
- Store expense information in a MySQL database.
- Handle HTTP requests using REST APIs.

## 🛠️ Technologies Used
- **Programming Language:** Java
- **Framework:** Spring Boot
- **Database:** MySQL
- **ORM:** Spring Data JPA / Hibernate
- **API Testing:** Postman
- **IDE:** Eclipse
- **Build Tool:** Maven
- **Dependency Management:** Maven

## 📂 Project Structure

```text
expenses
│
├── src/main/java
│   └── com/sanjay/expenses
│       │
│       ├── controller
│       │   └── ExpensesController.java
│       │
│       ├── model
│       │   └── Expenses.java
│       │
│       ├── service
│       │   ├── ExpensesService.java
│       │   └── ExpensesServiceImpl.java
│       │
│       └── ExpensesApplication.java
│
├── src/main/resources
│   └── application.properties
│
├── src/test/java
│
├── pom.xml
└── README.md
```

## 🔗 REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/expenses/createexpenses` | Create a new expense |
| GET | `/expenses/getexpenses/{eid}` | Get expense by ID |
| PUT | `/expenses/updateexpenses/{eid}` | Update an existing expense |
| DELETE | `/expenses/deleteexpenses/{eid}` | Delete an expense |

## 📝 Sample JSON Request

### Create Expense

**POST:** `/expenses/createexpenses`

```json
{
  "title": "Petrol",
  "amount": 1500,
  "category": "Travel",
  "date": "2026-12-26",
  "description": "Monthly petrol expenses"
}
```

### Update Expense

**PUT:** `/expenses/updateexpenses/1`

```json
{
  "title": "Shopping",
  "amount": 2500,
  "category": "Personal",
  "date": "2026-12-26",
  "description": "Clothes shopping"
}
```

## ⚙️ Database Configuration

Configure your MySQL database in `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expenses
spring.datasource.username=root
spring.datasource.password=your_password

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `your_password` with your MySQL password and configure the database name according to your setup.

Create the database:

```sql
CREATE DATABASE expenses;
```

## ▶️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/suroju-sanjay/expense-tracker-springboot.git
```

2. Open the project in Eclipse or your preferred Java IDE.
3. Configure MySQL credentials in `application.properties`.
4. Make sure the MySQL server is running.
5. Update Maven dependencies.
6. Run the Spring Boot application.
7. Test the REST APIs using Postman.

## 🧪 API Testing

All REST API endpoints can be tested using Postman.

Supported operations:
- Create Expense – POST
- Get Expense – GET
- Update Expense – PUT
- Delete Expense – DELETE

## 🎯 Learning Outcomes

- Understanding Spring Boot application architecture.
- Implementing RESTful web services.
- Performing CRUD operations.
- Working with Spring Data JPA and MySQL.
- Understanding Controller, Service, and Repository layers.
- Testing REST APIs using Postman.

## 👨‍💻 Developer

**Sanjay**

GitHub: https://github.com/suroju-sanjay

---

⭐ If you find this project useful, feel free to explore the repository and provide feedback.
