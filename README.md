# Seekr

**Seekr** is a high-performance, multithreaded command-line file search tool for Windows built in Java. It utilizes the **Flyweight Design Pattern** to efficiently manage resources while scanning multiple drives in parallel.

## Features
- **Multithreaded Search**: Scans all available drives (`C:\`, `D:\`, `E:\`, etc.) concurrently.
- **Flyweight Pattern**: Optimizes memory usage by sharing command objects.
- **Native Performance**: Leverages the Windows `where` command for rapid file indexing.
- **Real-time Feedback**: Displays search progress and results instantly.

## Project Structure
```
Seekr/
├── src/
│   └── com/
│       └── seekr/
│           ├── SeekrCLI.java              # Main Entry Point
│           ├── SearchCommand.java         # Command Interface
│           ├── CommandFactory.java        # Factory for Flyweights
│           ├── WhereCommandFlyweight.java # Concrete Flyweight Implementation
│           └── DriveSearchTask.java       # Runnable Task for Threads
└── README.md
```

## How to Compile & Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher.
- Windows OS (relies on `cmd` and `where`).

### 1. Compile
Open a terminal in the project root (`Seekr/`) and run:
```powershell
mkdir bin
javac -d bin src/com/seekr/*.java
```
*This compiles the source code and places the `.class` files into a `bin` directory, keeping your source clean.*

### 2. Run
To search for a file (e.g., `passwords.txt`), run:
```powershell
java -cp bin com.seekr.SeekrCLI passwords.txt
```

> **Note:** If you compiled directly in `src` (without `-d bin`), use `java -cp src com.seekr.SeekrCLI <filename>`.

## Usage
```text
Usage: java -cp bin com.seekr.SeekrCLI <filename>

Example:
  java -cp bin com.seekr.SeekrCLI key.txt
```
