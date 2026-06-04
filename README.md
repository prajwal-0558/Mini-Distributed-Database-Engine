# Distributed Database Management System

## Overview

The Distributed Database Management System is a Java-based project that demonstrates distributed query processing using a Coordinator–Worker architecture. The system distributes data across multiple worker nodes, processes queries in a distributed environment, and aggregates results before returning them to the client.

## Features

- Distributed query execution
- Coordinator–Worker architecture
- Data partitioning and replication
- Fault tolerance support
- SQLite database integration
- Client–Server communication using Java Sockets
- Query result aggregation
- Scalable distributed design

## Technologies Used

- Java
- SQLite
- JDBC
- Socket Programming
- Distributed Systems Concepts

## Project Structure

```text
Mini-Distributed-Database-Engine/
│
├── lib/
│   └── sqlite-jdbc.jar
│
├── data/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── distributeddb/
│                   ├── client/
│                   │   └── ClientApp.java
│                   ├── coordinator/
│                   │   ├── CoordinatorServer.java
│                   │   ├── ClientHandler.java
│                   │   └── QueryRouter.java
│                   ├── worker/
│                   │   └── WorkerNode.java
│                   └── dbcore/
│                       ├── DBConnection.java
│                       ├── QueryExecutor.java
│                       └── StorageEngine.java
│
└── README.md
```

## Prerequisites

- Java JDK 8 or above
- SQLite JDBC Driver

## Setup

Create the database folder:

```bash
mkdir data
```

## Compilation

Compile all project files:

```bash
javac -cp ".;lib/sqlite-jdbc.jar" -d . src/main/java/com/distributeddb/dbcore/*.java src/main/java/com/distributeddb/worker/*.java src/main/java/com/distributeddb/coordinator/*.java src/main/java/com/distributeddb/client/*.java
```

After successful compilation, the project is ready for execution.

## Execution Steps

### Start Worker Node 1

```bash
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.worker.WorkerNode 8091
```

Expected Output:

```text
Worker DB initialized
Worker running on port 8091
```

### Start Worker Node 2

```bash
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.worker.WorkerNode 8092
```

Expected Output:

```text
Worker DB initialized
Worker running on port 8092
```

### Start Coordinator Server

```bash
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.coordinator.CoordinatorServer
```

Expected Output:

```text
Coordinator running on port 8090
```

### Start Client Application

```bash
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.client.ClientApp
```

Expected Output:

```text
Enter query:
```

## Sample Queries

### Insert Records

```sql
INSERT INTO students VALUES (1,'A',10);
INSERT INTO students VALUES (2,'B',20);
```

### Retrieve Records

```sql
SELECT * FROM students;
```

## Sample Output

```text
1,A,10 | 2,B,20 |
```

## Fault Tolerance Test

1. Start both worker nodes.
2. Insert sample records.
3. Stop one worker node.
4. Execute a SELECT query.
5. The system should continue serving requests using the available node.

## Results

The Distributed Database Management System successfully performs distributed data storage, query execution, result aggregation, and fault-tolerant operations across multiple worker nodes. The coordinator efficiently routes queries and collects responses from worker nodes, ensuring reliable and scalable database operations.

## Future Enhancements

- Dynamic load balancing
- Cloud deployment support
- Query optimization techniques
- Advanced replication strategies
- Security and authentication mechanisms
- Real-time monitoring dashboard

## Authors
- Theetla Prajwal
- Samuel Abhishek

## License

This project was developed for academic and educational purposes.
