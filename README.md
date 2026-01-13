# AI-Assisted Text Classification API

A Spring Boot based REST API that uses an AI model to classify input text into **Complaint**, **Query**, **Feedback**, or **Other**.

---

## 📌 Project Description
This backend service receives a text string from the user, sends it to an AI language model for semantic classification, and returns the predicted category along with a confidence score.  
It is built as part of **Assignment 1: AI-Assisted Text Classification API**.

---

## 🛠 Technology Stack
- Java 17  
- Spring Boot  
- Spring Web  
- Spring WebFlux  
- OpenAI API  
- Maven  

---

## 📂 Project Structure

```
com.example.demo
│
├── TextClassifierApplication.java
├── controller
│   └── ClassificationController.java
├── service
│   └── AIClassificationService.java
└── model
    ├── ClassificationRequest.java
    └── ClassificationResponse.java
```

---

## 🚀 API Endpoint

### POST `/api/classify`

### Request Body
```json
{
  "text": "The application crashes when I try to login"
}
```

### Response
```json
{
  "category": "Complaint",
  "confidence": 0.85
}
```

### Error Response
```json
{
  "error": "Text input is required"
}
```

---

## 🧠 How AI Is Used
The API sends the input text to an AI language model (OpenAI GPT-4o-mini) with a prompt that asks it to classify the text into one of the following categories:

- Complaint  
- Query  
- Feedback  
- Other  

The AI returns only the category.  
Since the AI does not return a confidence score, a custom confidence mapping is applied:

| Category   | Confidence |
|------------|------------|
| Complaint  | 0.85 |
| Query      | 0.80 |
| Feedback   | 0.75 |
| Other      | 0.60 |

---

## ⚙️ Setup Instructions

### 1. Clone the repository
```
git clone <your-github-repo-url>
cd text-classifier
```

### 2. Add OpenAI API Key
Open the file:
```
src/main/resources/application.properties
```
Add:
```
openai.api.key=YOUR_OPENAI_API_KEY
```

---

### 3. Run the application
```
mvn spring-boot:run
```

The server will start on:
```
http://localhost:8080
```

---

## 🧪 Testing the API

Use **Postman** or **Thunder Client**.

### POST Request
```
http://localhost:8080/api/classify
```

Body → Raw → JSON
```json
{
  "text": "How do I reset my password?"
}
```

Expected response:
```json
{
  "category": "Query",
  "confidence": 0.80
}
```
