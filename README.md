# Mobile Recharge Management System

A small Java web project for practicing classes, objects, encapsulation, constructors, and methods. It uses sample plans stored in Java and does not require a database or payment gateway.

## Run in Eclipse

1. Import this folder with **File → Import → Existing Projects into Workspace**.
2. Configure Apache Tomcat 10.1 and add this project to the server.
3. Start the server and open `http://localhost:8080/MobileRechargeManagementSystem/`.
4. Enter a name, a 10-digit Indian mobile number, and an operator. Select a plan to see the recharge confirmation.

The Eclipse project targets Java 21 and Jakarta Servlet (Tomcat 10.1). If Eclipse does not recognize the servlet API, set the project's Targeted Runtimes to your Tomcat 10.1 installation.

## OOP concepts in this project

- `Customer`, `Plans`, and `RechargeTransaction` are classes; the servlet creates objects from them as a user moves through the flow.
- Their fields are private, and callers access values through methods such as getters (encapsulation).
- Constructors initialize customer, plan, and transaction objects.
- `PlansService` provides methods to list plans for an operator and find the selected plan.
- `UserServlet` accepts customer details, displays plans, and creates a transaction for the confirmation page.

Recharge confirmation is for this learning demo only. It does not contact a mobile operator, take payment, or save transactions permanently.
