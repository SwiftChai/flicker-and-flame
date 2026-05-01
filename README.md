# Inventory Management Application

A full-stack web application for managing parts and products in an inventory system, built with Spring Boot and Thymeleaf.

## Tech Stack

- **Backend:** Java 17, Spring Boot 2.6.6, Spring Data JPA, Spring MVC
- **Frontend:** Thymeleaf, Bootstrap 5, custom CSS
- **Database:** H2 (file-based persistence)
- **Build:** Maven

## Features

- View and search inventory of parts and products
- Add, update, and delete **in-house** and **outsourced** parts
- Add, update, and delete **products** with associated parts
- Associate or remove parts from products
- Purchase products with inventory validation (prevents overselling)
- Custom form validation with user-friendly error messages
- Responsive UI with navigation bar and About page

## Getting Started

**Prerequisites:** Java 17, Maven

```bash
git clone <repo-url>
cd d287-java-frameworks
mvn spring-boot:run
```

Open `http://localhost:8080` in your browser.

## Project Structure

```
src/main/java/com/example/demo/
├── controllers/   # Spring MVC controllers
├── domain/        # JPA entities (Part, InhousePart, OutsourcedPart, Product)
├── repositories/  # Spring Data CRUD repositories
├── service/       # Service layer
└── validators/    # Custom Bean Validation constraints

src/main/resources/
├── templates/     # Thymeleaf HTML templates
└── static/css/    # Custom styles
```
