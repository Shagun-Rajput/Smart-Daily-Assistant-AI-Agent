# J-Agents: Local Generative AI Assistant

## 🚀 Overview

This project now includes a production-ready Smart Deal Finder AI Agent implemented with **Spring AI, Spring Boot, Ollama, and Phi-3**. The agent can interpret budget-based shopping queries, search across platforms, compare results, and return only clean actionable links.

## 🔹 Key Features

- Standard GenAI endpoint for one-shot prompt responses
- Smart Deal Finder agent for session-aware product recommendations
- In-memory search tools simulating Amazon and Flipkart product discovery
- Budget parsing, filtering, ranking, and link-only response formatting
- Java-based architecture for enterprise-ready AI capabilities

## 💡 Why Java?

Java provides enterprise-grade stability, strong typing, and easy integration with Spring AI, making it a great choice for building intelligent production systems.

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.3.2**
- **Spring AI 1.0.0**
- **Ollama**
- **Phi-3 LLM**
- **Maven**
- **REST APIs**

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6+
- Ollama installed and running locally
- Phi-3 model pulled in Ollama (`ollama pull phi3`)

## 🚀 Installation & Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Shagun-Rajput/J-Agents.git
   cd J-Agents
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Start Ollama and load Phi-3:**
   ```bash
   ollama serve
   ollama pull phi3
   ```

4. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080/jagent`.

## 📖 API Usage

### 1) Standard Generative AI

Use this endpoint for a single AI response.

**POST** `/jagent/ask-ai`

#### Request
```json
{
  "message": "Tell me about DBMS..."
}
```

#### Example cURL
```bash
curl --location 'http://localhost:8080/jagent/ask-ai' \
  --header 'Content-Type: application/json' \
  --data '{"message":"Tell me about DBMS..."}'
```

### 2) Smart Deal Finder Agent

Use this endpoint to get shopping recommendations under a budget across Amazon and Flipkart.

**POST** `/jagent/agent`

#### Request
```json
{
  "sessionId": "user123",
  "message": "Suggest best laptop under ₹60,000 from Flipkart & Amazon"
}
```

#### Example cURL
```bash
curl --location 'http://localhost:8080/jagent/agent' \
  --header 'Content-Type: application/json' \
  --data '{"sessionId":"user123", "message":"Suggest best laptop under ₹60,000 from Flipkart & Amazon"}'
```

#### Example Response
```json
{
  "response": "Top 3 laptop deals under ₹60000:\n\n1. ASUS Vivobook Go 14\nhttps://amazon.in/asus-vivobook-go-14\n\n2. Lenovo IdeaPad Slim 3\nhttps://flipkart.com/lenovo-ideapad-slim-3\n\n3. Acer Aspire 5\nhttps://amazon.in/acer-aspire-5",
  "sessionId": "user123"
}
```

### Agent behavior

- Parses buyer intent from the query
- Performs simulated searches across Amazon and Flipkart
- Filters products under the requested budget
- Ranks products by rating and price
- Returns a clean top-3 list of product names and links only

## 🤖 GenAI vs Agent

- **Generative AI (`/ask-ai`)**: one-shot prompt-response generation
- **Smart Deal Finder Agent (`/agent`)**: budget-aware product recommendation flow with search, filtering, ranking, and clean output

## 🌟 Future Enhancements

- 🔸 Add real product search integrations for Amazon and Flipkart APIs
- 🔸 Add vector-based retrieval and RAG for product knowledge
- 🔸 Add multi-platform comparison across more marketplaces
- 🔸 Add agent memory and follow-up refinement abilities

---
