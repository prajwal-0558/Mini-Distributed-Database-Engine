Distributed Database Management System
Overview
The Distributed Database Management System is a Java-based project that demonstrates distributed query processing using a coordinator–worker architecture. The system distributes data across multiple worker nodes, executes queries in a distributed environment, and aggregates results before returning them to the client.

Features
Distributed query execution

Coordinator–Worker architecture

Data partitioning across multiple nodes

Data replication for reliability

Fault tolerance support

SQLite database integration

Client-server communication using Java Sockets

Aggregated query results

System Architecture
Client
   |
   v
Coordinator Server
   |
   +------ Worker Node 1 (Port 8091)
   |
   +------ Worker Node 2 (Port 8092)
Technologies Used
Java

SQLite

JDBC

Socket Programming

Distributed Computing Concepts

Project Structure
src/
 └── main/
     └── java/
         └── com/
             └── distributeddb/
                 ├── client/
                 ├── coordinator/
                 ├── worker/
                 └── dbcore/
Installation & Setup
Prerequisites
Java JDK 8 or above

SQLite JDBC Driver

Compile Project
javac -cp ".;lib/sqlite-jdbc.jar" -d . src/main/java/com/distributeddb/dbcore/*.java src/main/java/com/distributeddb/worker/*.java src/main/java/com/distributeddb/coordinator/*.java src/main/java/com/distributeddb/client/*.java
Execution Steps
Step 1: Start Worker Node 1
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.worker.WorkerNode 8091
Step 2: Start Worker Node 2
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.worker.WorkerNode 8092
Step 3: Start Coordinator Server
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.coordinator.CoordinatorServer
Step 4: Start Client Application
java -cp ".;lib/sqlite-jdbc.jar" com.distributeddb.client.ClientApp
Sample Queries
Insert Data
INSERT INTO students VALUES (1,'A',10);
INSERT INTO students VALUES (2,'B',20);
Retrieve Data
SELECT * FROM students;
Expected Output
1,A,10 | 2,B,20 |
Fault Tolerance Test
Stop one worker node.

Execute a SELECT query.

The system should continue functioning using available replicas.

Results
The system successfully performs distributed data storage, query execution, result aggregation, and fault-tolerant operations across multiple worker nodes.

Future Enhancements
Cloud deployment support

Dynamic load balancing

Advanced query optimization

Enhanced security mechanisms

Multi-node scalability

Real-time monitoring dashboard

Authors
Samuel Abhishek

Theetla Prajwal

License
This project is developed for educational and academic purposes.
