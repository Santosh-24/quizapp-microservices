# 📚 QuizApp Microservices

A practice project built using **Spring Boot Microservices Architecture**.  
This project demonstrates how to design, build, and run a distributed system with multiple independent services.  

---

## 🚀 Project Structure
```
quizapp-microservices/
 ┣ api-gateway/        # Entry point - routes requests to backend services
 ┣ question-service/   # Manages questions (CRUD APIs)
 ┣ quiz-service/       # Handles quiz logic (fetching questions, evaluating answers)
 ┣ service-registry/   # Eureka service registry for service discovery
```

---

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot**
- **Spring Cloud Netflix Eureka** (Service Registry)
- **Spring Cloud Gateway** (API Gateway)
- **Maven** (Build Tool)

---

## ⚙️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/quizapp-microservices.git
   cd quizapp-microservices
   ```
2. Start the services in order:
   - Run `service-registry` (Eureka server).
   - Run `question-service`.
   - Run `quiz-service`.
   - Run `api-gateway`.

3. Access services via API Gateway:
   ```
   http://localhost:8765/{service-endpoint}
   ```

   Example:
   - `http://localhost:8765/question-service/questions`
   - `http://localhost:8765/quiz-service/quizzes`

---

## 📌 Features
✅ Microservices-based architecture  
✅ Centralized service registry (Eureka)  
✅ API Gateway for routing  
✅ Independent deployability of services  
✅ RESTful APIs  

---

## 🔗 Example API Endpoints

### 📖 Question Service
**Base URL:** `http://localhost:8765/question-service`  

- **Get all questions**  
  `GET /questions`  
  **Response:**  
  ```json
  [
    { "id": 1, "question": "What is Java?", "answer": "A programming language" },
    { "id": 2, "question": "What is Spring Boot?", "answer": "A Java framework" }
  ]
  ```

- **Add new question**  
  `POST /questions`  
  **Request:**  
  ```json
  { "question": "What is microservices?", "answer": "Architecture style" }
  ```  
  **Response:**  
  ```json
  { "id": 3, "question": "What is microservices?", "answer": "Architecture style" }
  ```

---

### 📝 Quiz Service
**Base URL:** `http://localhost:8765/quiz-service`  

- **Get all quizzes**  
  `GET /quizzes`  
  **Response:**  
  ```json
  [
    { "id": 1, "title": "Java Basics", "questions": [1, 2] }
  ]
  ```

- **Create new quiz**  
  `POST /quizzes`  
  **Request:**  
  ```json
  { "title": "Spring Boot Quiz", "questions": [2, 3] }
  ```  
  **Response:**  
  ```json
  { "id": 2, "title": "Spring Boot Quiz", "questions": [2, 3] }
  ```

---

## 🔮 Future Enhancements
- Add **Config Server** for centralized configuration  
- Add **Database support** (MySQL/Postgres)  
- Implement **JWT Security**  
- Dockerize services for containerized deployment  
- Deploy on AWS  

---

## 📷 Architecture Diagram (High-Level)
```
          +------------------+
          |   API Gateway    |
          +------------------+
                  |
   +-----------------------------+
   |                             |
+---------+              +---------------+
|  Quiz   |              |   Question    |
| Service |              |   Service     |
+---------+              +---------------+
        \                       /
         \                     /
          +-------------------+
          |  Service Registry |
          +-------------------+
```

---

## 👨‍💻 Author
**Santosh Jagga**  
🚀 Exploring Java, Spring Boot & Microservices  
