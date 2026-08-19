# Java Information Retrieval Engine

A Java-based search engine foundation for document indexing, text preprocessing, and relevance ranking using Object-Oriented Programming (OOP) and Java NIO.

---

## Overview

This project provides the core architectural foundation for a standalone Information Retrieval (IR) system in Java. Designed without external dependencies, it demonstrates raw Java data manipulation, file system I/O streaming, domain modeling, and modular system design.

---

## Architecture

```text
┌───────────────────────────────────────────────────────────┐
│                    Document Corpus                        │
│                   documents/*.txt                         │
└─────────────────────────────┬─────────────────────────────┘
                              │
                              ▼
┌───────────────────────────────────────────────────────────┐
│                     loader.FileLoader                     │
│         Uses Java NIO (Files.newDirectoryStream)          │
└─────────────────────────────┬─────────────────────────────┘
                              │
                              ▼
┌───────────────────────────────────────────────────────────┐
│                     models.Document                       │
│        Encapsulates ID, File Name, and Text Content       │
└─────────────────────────────┬─────────────────────────────┘
                              │
                              ▼
┌───────────────────────────────────────────────────────────┐
│               Driver Application (Main.java)              │
│                Orchestrates pipeline execution             │
└───────────────────────────────────────────────────────────┘
```

---

## Current Status & Feature Matrix

| Feature Module | Implementation Status | Description |
| :--- | :--- | :--- |
| **Directory File Loader** | Implemented | Reads document text files from filesystem using Java NIO directory streams (`FileLoader.java`) |
| **Document Domain Model** | Implemented | Encapsulated POJO tracking document IDs, names, and raw text (`Document.java`) |
| **Tokenizer & Preprocessing** | Planned Roadmap | Text cleaning, lowercased tokenization, and stop-word removal (`Tokenizer.java`) |
| **Inverted Indexing** | Planned Roadmap | Mapping terms to posting lists with term frequencies |
| **TF-IDF Vector Scoring** | Planned Roadmap | Term Frequency–Inverse Document Frequency numerical weighting |
| **Relevance Search Ranking** | Planned Roadmap | Vector Space Model (VSM) ranking with Cosine Similarity |

---

## Tech Stack

* **Language**: Java (JDK 17+)
* **APIs Used**: Java NIO (`java.nio.file.Files`, `DirectoryStream`, `Path`), Java Collections Framework (`List`, `ArrayList`)
* **Architecture**: Object-Oriented Design (OOD)

---

## Project Structure

```text
java-search-engine/
├── documents/                # Sample text documents corpus
│   ├── doc1.txt
│   ├── doc2.txt
│   └── doc3.txt
├── src/
│   ├── loader/
│   │   └── FileLoader.java   # NIO document file system reader
│   ├── models/
│   │   └── Document.java     # Document domain model
│   ├── preprocessing/
│   │   └── Tokenizer.java    # Text tokenization module (in development)
│   └── Main.java             # Entry point driver class
└── README.md
```

---

## Compilation & Execution Guide

### Prerequisites
* JDK 17 or higher installed (`javac` and `java` available on PATH)

### Compilation Steps

1. Navigate to the `src/` directory:
   ```bash
   cd "java search engine/src"
   ```

2. Compile all Java source files:
   ```bash
   javac loader/*.java models/*.java preprocessing/*.java Main.java
   ```

3. Run the driver application:
   ```bash
   java Main
   ```

---

## Software Engineering Takeaways

* **Java NIO File Streaming**: Utilized `DirectoryStream<Path>` for memory-efficient directory reading rather than loading all files into memory at once.
* **Modular Object-Oriented Design**: Separated concerns cleanly across loader, domain model, and preprocessing packages.

---

## License

This project is currently unlicensed. An open-source license such as [MIT](https://choosealicense.com/licenses/mit/) is recommended for community distribution.
