# E-Wallet-System

# 💳 Cat Wallet System (Java Console Application)

A fully functional **E-Wallet system** built using Java, following a structured, phase-based implementation approach (Signup → Login → Transactions → Admin Panel).

This project simulates a real-world digital wallet with authentication, balance management, and administrative controls.

---

## 🚀 Features

### 🔐 Authentication

* User registration with validation:

  * Username (unique, format rules)
  * Password (complexity rules)
  * Phone number (Egypt format, unique)
  * Age (≥ 18)
* Secure login system
* Max login attempts limit
* Password change functionality

---

### 👤 User Features

* Deposit money
* Withdraw money
* Transfer funds between users
* View account details
* Change password
* Deactivate account
* Delete account

---

### 🛠️ Admin Features

* View all accounts (tabular format)
* View all transactions per user
* Delete any account
* Activate / deactivate accounts

---

### 🧾 Transaction System

* Tracks:

  * Deposits
  * Withdrawals
  * Transfers
* Each account maintains its own transaction history

---

### ⚙️ System Features

* Input validation & error handling
* Role-based access control (Admin / User)
* Clean menu-driven console UI
* In-memory data storage using `HashMap`

---

## 🧑‍💻 Default Admin Account

The system automatically creates an admin account on startup:

```
Username: IAM
Password: IAM123
```

---

## 🏗️ Project Structure

```
src/
│
├── app/
│   ├── Main.java
│   └── MenuHandler.java
│
├── models/
│   ├── Account.java
│   ├── Transaction.java
│   └── Wallet.java
│
├── services/
│   ├── AuthService.java
│   ├── AccountService.java
│   └── AdminService.java
```

---

## 🧠 Design Overview

* **Account** → Core user entity
* **Wallet** → In-memory storage (Map-based)
* **Services Layer**:

  * AuthService → authentication logic
  * AccountService → user operations
  * AdminService → admin controls
* **MenuHandler** → handles UI navigation

---

## ▶️ How to Run

1. Clone the repository:

```
git clone https://github.com/your-username/cat-wallet.git
```

2. Open in IntelliJ / Eclipse

3. Run:

```
Main.java
```

---

## 🧪 Example Flow

```
1. Sign up
2. Login
3. Deposit money
4. Transfer to another user
5. View transactions
6. Logout
```

---

## ⚠️ Notes

* Data is stored **in memory only** (no database)
* Restarting the app will reset all data
* Input validation is implemented to prevent crashes

---

## 🌟 Future Improvements

* Persistent storage (File / Database)
* GUI (JavaFX / Swing)
* Transaction filtering & search
* Password encryption
* REST API version (Spring Boot)

---

## 📌 Author

Developed as part of a structured OOP & system design practice project.

---

## 📄 License

This project is open-source and available for educational purposes.
