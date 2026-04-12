# J-Agents: Autonomous AI Agent

## 🚀 Overview

J-Agents is a production-ready **Autonomous AI Agent** built with **Spring AI, Spring Boot, Ollama, and Llama3**. This intelligent system can interpret user intent, autonomously invoke tools, search across platforms, compare results, and return clean, actionable recommendations—all powered by local LLM inference.

### Smart Deal Finder Agent
The core agent is a **Smart Deal Finder** that enables budget-aware product discovery across e-commerce platforms. Users provide shopping intent, and the agent autonomously handles budget parsing, multi-platform search, filtering, ranking, and clean link extraction.

## 🔹 Key Features

- ✨ **Autonomous AI Agent** — Interprets intent and autonomously decides when to invoke tools
- 🔍 **Smart Deal Finder** — Budget-aware product recommendations across multiple platforms
- 🛠️ **Tool-Enabled** — Built-in tools for search, filtering, ranking, and comparison
- 💰 **Budget Parsing** — Extracts budget and category intent from natural language
- 📱 **Multi-Platform Search** — Simulates Amazon and Flipkart product discovery (extensible to real APIs)
- ⚡ **Local LLM** — Powered by Llama3 via Ollama for privacy and offline capability
- 🎯 **Clean Output** — Returns actionable product links without noise
- 🚀 **Enterprise-Grade** — Pure Java architecture with Spring AI for production reliability

## 💡 Why Java?

Java provides enterprise-grade stability, strong typing, and easy integration with Spring AI, making it a great choice for building intelligent production systems.

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.3.2**
- **Spring AI 1.0.0**
- **Ollama** (local LLM runtime)
- **Llama3** (autonomous reasoning engine)
- **Maven**
- **REST APIs**

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Ollama installed and running locally
- Llama3 model pulled in Ollama (`ollama pull llama3`)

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

3. **Start Ollama and load Llama3:**
   ```bash
   ollama serve
   ollama pull llama3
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

### 2) Autonomous Smart Deal Finder Agent

The intelligent agent endpoint that autonomously processes shopping requests, invokes tools, and returns curated recommendations.

**POST** `/jagent/agent`

#### How it works
1. User provides shopping intent (e.g., budget + product category)
2. Agent parses the natural language query
3. Agent autonomously invokes search tools for multiple platforms
4. Merges, filters, ranks, and formats results
5. Returns clean, actionable links to the best deals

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

### Agent Architecture

**Intent Parsing** → **Tool Invocation** → **Result Merging** → **Filtering** → **Ranking** → **Clean Output**

- Autonomous reasoning powered by Llama3
- Built-in tools: `searchAmazon()`, `searchFlipkart()`, `filterByBudget()`, `compareProducts()`
- In-memory session context per `sessionId`
- Fast execution using local LLM inference

## 🤖 GenAI vs Autonomous Agent

| Feature | GenAI (`/ask-ai`) | Autonomous Agent (`/agent`) |
|---------|-------------------|------------------------------|
| Behavior | One-shot response to prompt | Multi-step autonomous reasoning |
| Tools | None | Automatic tool invocation |
| Decision Making | Responds to query | Decides which tools to use |
| Output | Raw LLM response | Structured, curated results |
| Use Case | General questions | Goal-oriented tasks |
| Powered By | Llama3 | Llama3 with autonomous reasoning |

## 🌟 What's Ahead: Evolution of J-Agents

J-Agents represents a progressive journey through the AI landscape:

### Phase 1: Generative AI (Current) ✅
- Standard prompt-response GenAI via `/ask-ai`
- Foundation for all downstream capabilities
- Powered by Llama3

### Phase 2: Autonomous AI Agents (Current) ✅
- Multi-step reasoning with tool invocation
- Smart Deal Finder agent demonstrating real-world use case
- Session-aware stateful interactions
- Budget parsing and intent understanding

### Phase 3: Model Context Protocol (MCP) 🚀
- Standardized tool definition framework
- Cross-platform tool interoperability
- Industry-standard agent communication
- Seamless integration with other AI systems

### Phase 4: Multi-LLM & Advanced Reasoning 🚀
- Support for GPT-4, Claude, Mistral, and other open models
- Model selection based on task complexity
- Ensemble reasoning for improved accuracy
- Llama3 → Llama2 → Mistral switching capabilities
- Cost and performance optimization

### Phase 5: Enterprise Features 🚀
- Retrieval-Augmented Generation (RAG) for product knowledge bases
- Real Amazon & Flipkart API integrations
- Persistent agent memory and learning
- Multi-platform agent orchestration
- Advanced agentic capabilities (research, negotiation, follow-up refinement)

## 💭 About This Project

**J-Agents** is built for developers and teams exploring the cutting edge of AI:

- **GenAI Foundation**: Start with basic LLM chat endpoints
- **Agent Reasoning**: Learn autonomous decision-making and tool orchestration
- **Enterprise Ready**: Understand production-grade Spring AI architecture
- **Future Proof**: Design for MCP compliance and multi-LLM flexibility

### Key Learning Outcomes

This project teaches:
- ✅ Spring AI integration with local LLMs (Ollama + Llama3)
- ✅ Autonomous agent patterns with tool invocation
- ✅ Natural language intent parsing and extraction
- ✅ Multi-source data aggregation and ranking
- ✅ Session-based stateful AI interactions
- ✅ Clean API design for AI backends
- ✅ Local-first AI for privacy and control
- ✅ Roadmap to enterprise agentic systems

## 📚 Roadmap Timeline

| Phase | Focus | Status | Timeline |
|-------|-------|--------|----------|
| Phase 1 | Generative AI | ✅ Done | Q1 2024 |
| Phase 2 | Autonomous Agents | ✅ Done | Q2 2024 |
| Phase 3 | Model Context Protocol | 🔄 In Progress | Q3 2024 |
| Phase 4 | Multi-LLM Support | 📅 Planned | Q4 2024 |
| Phase 5 | Enterprise Features | 📅 Planned | Q1 2025 |

## 🤝 Contributing

Contributions welcome! Areas to explore:
- MCP server implementation
- Real marketplace API integrations
- Vector database RAG implementation
- Additional LLM model support
- Performance optimizations

---

**J-Agents: From GenAI to Agentic AI** 🚀
