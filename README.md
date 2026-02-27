Nexus-1: E-commerce Backend Engine
A robust Spring Boot backend for an e-commerce platform, featuring secure authentication, transactional order processing, and automated inventory management.

🚀 Key Features
Security: Implemented custom AuthenticationProvider with BCrypt hashing for secure user access.

Transactional Integrity: Utilized @Transactional to ensure atomicity during order placement and stock deduction.

Inventory Management: Real-time stock updates with automated validation to prevent "Out of Stock" sales.

Global Exception Handling: Centralized @ControllerAdvice to provide clean, structured JSON error responses.

Input Validation: Strict data integrity using spring-boot-starter-validation.

💻 Tech Stack
Java 17+

Spring Boot 3.x (Security, Data JPA, Web)

MySQL (Database)

Lombok (Boilerplate reduction)

Postman (API Testing)

🛠️ How to Run
Clone the repository.

Update application.properties with your MySQL credentials.

Run the application through IntelliJ IDEA Ultimate or Eclipse.

Access the API via localhost:8080.

🏆 Project Completion Summary
You have successfully built:

User Authentication (Devil/Devil1 registration and login).

Product CRUD (Adding and searching items like your Gaming Laptop).

Order Logic (Handling complex relationships between Users, Products, and Orders).

Error Resilience (Handling recursion and validation errors).