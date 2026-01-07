# Pharmacy Management

A comprehensive desktop application designed to streamline the operations of a pharmacy. This Java Swing-based system efficiently manages medicines, employees, customers, and sales transactions using a Microsoft SQL Server database.

## Features

- **User Authentication**: Secure Login/Signup system with role-based access (Admin and Employee).
- **Medicine Management**:
  - Add, Update, Delete, and Search for medicines.
  - Track medicine details: Category, Supplier, Expiry Date, Price, and Stock status.
- **Employee Management** (Admin only):
  - Manage staff records (Profile, Salary, Shift).
- **Customer Management**:
  - Store customer information and purchase history.
- **Sales & Invoicing**:
  - Create invoices and manage order details.
  - Calculate total sales automatically.
- **Statistics & Reporting**:
  - View daily sales summaries.
  - Track total revenue and number of invoices.

## Technologies Used

- **Language**: Java
- **GUI Framework**: Java Swing
- **Database**: Microsoft SQL Server
- **Libraries**:
  - `mssql-jdbc`: Database connectivity.
  - `jcalendar`: Date picker components.
  - `jgoodies-forms`: layout management.

## Installation & Setup

### Prerequisites

- **Java Development Kit (JDK)** (version 8 or higher).
- **Microsoft SQL Server**.
- **Eclipse IDE** (recommended) or any Java IDE.

### Step-by-Step Guide

1. **Clone the repository**
   ```bash
   git clone https://github.com/bichle04/pharmacy-management.git
   cd pharmacy-management
   ```

2. **Database Setup**
   - Create a database named `QLHT` in SQL Server.
   - Execute the necessary SQL scripts (not included) or manually create tables: `ACCOUNT`, `THUOC`, `NHANVIEN`, `KHACHHANG`, `HOADON`, `CT_HOADON` matching the schema in `src/qliHieuThuoc/XuLi.java`.

3. **Configure Connection**
   - Open `src/qliHieuThuoc/XuLi.java`.
   - Update the database connection URL, username, and password:
     ```java
     String userName = "your_username";
     String password = "your_password";
     String url = "jdbc:sqlserver://localhost:1433;databaseName=QLHT";
     ```

4. **Run the Application**
   - Open the project in Eclipse.
   - Run `src/qliHieuThuoc/Login.java` or `src/qliHieuThuoc/MainAdminql.java` to start the application.