# J-Agents: Local Generative AI Assistant

## 🚀 Overview

A Local Generative AI Assistant using **Spring AI, Spring Boot, Ollama, and the Phi-3 LLM**. This project exposes a REST API that enables real-time AI interactions while ensuring data privacy through locally hosted models.

## 🔹 Key Features

- Integrated Spring AI with a locally hosted Phi-3 model via Ollama
- Developed RESTful APIs for seamless AI interaction
- Enabled secure, cost-effective, and offline GenAI capabilities
- Designed a scalable, Java-based architecture for enterprise use cases

## 💡 Why Java?

Java offers enterprise-grade scalability, robust security, and seamless integration with modern AI frameworks—making it ideal for building production-ready intelligent applications.

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot 3.3.2**
- **Spring AI 1.0.0**
- **Ollama**
- **Phi-3 LLM**
- **Maven**
- **REST APIs**
- **cURL**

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

3. **Ensure Ollama is running and Phi-3 model is available:**
   ```bash
   ollama serve  # Start Ollama server if not running
   ollama pull phi3  # Pull the Phi-3 model
   ```

4. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080/jagent`.

## 📖 Usage

### API Endpoint

**POST** `/jagent/ask-ai`

Send a JSON payload with your message to interact with the AI.

#### Request Body
```json
{
  "message": "Tell me about DBMS..."
}
```

#### Response
```json
A Database Management System (DBMS) is a software system that uses a standard method of cataloging, storing, retrieving, and processing data. It'tablets manage large amounts of information by using various database models to organize the data in ways that facilitate efficient access, manipulation, updating, and administration. Here are some key points about DBMS:

1. Purpose - The main purpose of a DBMS is to provide users with an interface for managing databases while ensuring security and integrity checks on the stored information through validation rules called constraints. 
2. Types - There are several types of DBMS, including relational (RDBMS), NoSQL or non-relational, object-oriented, hierarchical, network, columnar storage, graph database management systems among others. Each type has unique characteristics and is suitable for different use cases based on data size, relationships between the information, processing requirements etc.
3. Features - A typical DBMS comes with features like backup and recovery options to restore lost or damaged information, concurrent access control mechanisms that allow multiple users simultaneous interactions while maintaining consistency of shared resources (i.e., locking mechanism), replication for distributing data across different databases in various locations for redundancy purposes as well as load balancing among servers when there are high volumes of requests to the database server, and indexing techniques used with relational DBMSs that help speed up search operations on large datasets; etc.
4. Popular systems - Some popular commercially available standalone or open-source DBMS software includes Oracle Database (proprietary), Microsoft SQL Server(proprietary) MySQL/MariaDB, PostgreSQL and MongoDB among others each with their unique features that cater to different needs for data storage management tasks;
5. Open source - Many free and proprietary systems are available as open-source software like SQLite (embedded database), MariaDB which is a fork of MySQL or Couchbase(N1) etc.; 6. Security measures employed by DBMSs include encryption techniques to protect sensitive information, access control mechanisms such as user authentication using usernames and passwords with varying levels of privileges assigned based on the nature/purpose (i.e., read-only vs admin rights), auditing functionalities that track every transaction made within a database for accountability purposes;
7. Implementation - DBMSs can be implemented through various programming languages such as Java, C++, Python etc.; they may run under different operating systems like Windows Server or Linux and on hardware of varying power levels (i.e., from high-end servers to low-powered laptops). Some popular open source implementations include PostgreSQL, MySQL/MariaDB which are written in C++ while Oracle Database is developed using Java;
8. Relational Model - In a relational DBMSs data can be represented as tables with rows and columns where each row represents an individual record (i.e., entity) within the database subject to constraints enforced through foreign keys or other methods of validation that maintain referential integrity between related entities in different tables;
9. ACID Principles - A set of principles called "ACID" stand for Atomicity, Consistency, Isolation and Durability which are used by DBMSs as a foundation to ensure data reliability when executing concurrent transactions on the same dataset while maintaining transactional integrity (i.e., all changes made within an atomic block will either succeed or fail together).
10. Data warehousing - Some specialized systems known as "Data Warehouses" are designed specifically for handling large volumes of unstructured data from multiple sources which require complex processes to analyze and extract insights using ETL (Extract, Transform & Load) operations; 
```

#### Example cURL Command
```bash
curl --location 'http://localhost:8080/jagent/ask-ai' \
--header 'Content-Type: application/json' \
--data '{"message":"Tell me about DBMS..."}'
```

## 🌟 Future Enhancements

What's Ahead :

- 🔸 **Model Context Protocol (MCP)** using Java
- 🔸 **AI Agents** for autonomous task execution
- 🔸 **Retrieval-Augmented Generation (RAG)**
- 🔸 **Integration** with multiple LLMs and vector databases



---