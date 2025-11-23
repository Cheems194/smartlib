# 📚 Smart Library Management System (In-Memory) — Java Project

A clean, modular, in-memory Library Management System built using **Java 17+**, **OOP principles**, and **Maven**.  
This project was developed as part of the **VITyarthi – Build Your Own Project** requirement and satisfies all mandatory guidelines, including functional modules, non-functional specs, architecture, and documentation.

---

## ⭐ Key Features

### 👤 User Management
- Register new users  
- List all users  

### 📘 Book Management
- Add new books  
- Track total & available copies  
- List all books  

### 🔄 Loan Management
- Borrow a book  
- Return a book  
- Auto-update availability  
- Detect overdue loans  
- List all loans  

### ⚙ System Architecture
- **CLI Layer** (user interface)  
- **Service Layer** (business logic)  
- **DAO Layer** (in-memory storage)  
- **Model Layer** (entities)  

No database is required — the system uses **ConcurrentHashMap** + **AtomicInteger** for in-memory persistence.

---

## 🧭 Project Structure

