# NexVault
NexVault – Bank Management System is a Java-based web application designed to simplify basic banking operations. The system provides facilities for customer registration, account management, balance inquiry, deposits, withdrawals, fund transfers, and transaction history. 
The application uses JSP, HTML, and CSS for the frontend, Java Servlets for request processing, JDBC for database connectivity, Apache Tomcat as the web server, and MySQL for data storage.The main objective of this project is to demonstrate how Java technologies can be used to develop a database-driven banking application. It provides an organized method of maintaining customer information and account records while reducing manual work.

# Key Features:
1. Account Registration and Login: Allows new users to register with full name, email, phone number, and password, then log in to access their dashboard.
2. Account Overview Dashboard: Shows greeting, account number, account type (such as Savings), current balance, and quick actions for Deposit, Withdraw, Transfer,     and Transactions.
3. Deposits and Withdrawals: Updates account balances and logs corresponding transaction records with timestamps.
4. Fund Transfers: Transfers funds between accounts and records both Transfer Sent and Transfer Received entries.
5. Transaction History: Displays past operations with ID, type, amount, and date/timestamp.

# Database Schema Overview:
1. users: Stores user identity and login records (id, full_name, email, phone, password, created_at).
2. accounts: Tracks bank accounts and balances (id, user_id, account_number, balance, account_type).
3. transactions: Records financial operations (id, account_number, transaction_type, amount, transaction_date).
4. customers: Manages customer profile records alongside account data.

# Engineering and Security Considerations (Future Hardening):
1. Atomic Multi-Account Transfers: Wrap balance updates and transaction inserts inside explicit database transactions (commit/rollback) so partial updates cannot      occur on failure.
2. SQL Injection Prevention and Password Hashing: Use PreparedStatement across queries, enforce server-side balance and input checks, and hash passwords with     BCrypt or Argon2 instead of storing raw passwords.
3. Testing and Observability: Add automated tests for insufficient funds, invalid receiver accounts, and concurrent transfers, plus structured logging.

# Setup and Local Execution:
Prerequisites: JDK, Apache Tomcat Server, MySQL Server and MySQL Workbench, MySQL Connector/J, IDE (Eclipse or IntelliJ IDEA), and a web browser.
Steps:
1. Create the database and tables in MySQL and configure JDBC connection settings.
2. Add MySQL Connector/J to the project classpath or Tomcat lib folder.
3. Deploy the application to Apache Tomcat and start the server.
4. Open http://localhost:8080/BankManagementSystem/index.jsp (or your deployed context path) in a browser.
