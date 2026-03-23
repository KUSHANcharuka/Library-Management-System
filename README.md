# 📚 Simple Library Management System (Java)

A **desktop-based Simple Library Management System** developed using **Java (Swing)** with **MySQL database integration**.
This system allows users to manage **Books and DVDs** efficiently by performing basic library operations such as adding, borrowing, updating, returning, and viewing items.

---

## 🚀 Project Overview

This project was developed to demonstrate the implementation of:

* Java Desktop Application Development
* Database Connectivity (JDBC)
* CRUD Operations
* Library Item Management Logic

The system is designed for **small-scale library environments** and academic learning purposes.

---

## 🔐 Default Login Credentials

| Username | Password |
| -------- | -------- |
| admin    | admin    |

---

## 🖥️ System Dashboard Features

After login, the user is redirected to a **simple dashboard** where they can manage **Books or DVDs**.

### 📌 Functionalities

* ➕ **Add Items** (Book / DVD)
* 📖 **Borrow Items**
* ✏️ **Update Item Details**
* 🔄 **Return Borrowed Items**
* 📋 **View All Items**
* 🔐 **Logout Option**
* ❌ **Close Button** to terminate the application

---

## 🗄️ Database Design

* Database: **MySQL**
* Tool Used: **phpMyAdmin**
* Connection Method: **JDBC**

The database stores:

* Item Information (Book / DVD)
* Borrowing Records

---

## 🛠️ Technologies Used

* **Java (Swing)**
* **MySQL**
* **phpMyAdmin**
* **JDBC**
* **NetBeans (IDE)**

---

## ⚙️ How to Run the Project

1. Clone the repository

```bash
git clone https://github.com/your-username/library-management-system.git
```

2. Import the **SQL file** into phpMyAdmin.

3. Update database credentials in the Java project:

```java
String url = "jdbc:mysql://localhost:3306/library";
String user = "root";
String password = "";
```

4. Run the project using your IDE.

---

## 🎯 Learning Outcomes

* Implemented real-world **Library Management Logic**
* Practiced **Database Connectivity using JDBC**
* Designed **User Interface with Java Swing**
* Applied **CRUD Operations in Desktop Applications**

---

## 📸 Screenshots

### 🔐 Login Screen

![Login](screenshots/Login.png)

### 🖥️ Dashboard

![Dashboard](screenshots/Dashboard.png)

### ➕ Add Book

![Addbook](screenshots/Addbook.png)

### 📀 Borrow DVD

![BorrowDVD](screenshots/BorrowDVD.png)

### ✏️ Update Book

![UpdateBook](screenshots/UpdateBook.png)

### 🔄 Return DVD

![ReturnDVD](screenshots/ReturnDVD.png)

### 📋 View All Items

![ViewAllItems](screenshots/ViewAllItems.png)

---

## 👨‍💻 Author

**Kushan Charuka Kumarasiri**
Undergraduate – BSc (Hons) Computer Science

---
