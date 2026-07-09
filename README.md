# 💬 Java TCP Client-Server Chat Application

A simple real-time chat application built using Java TCP sockets. This project demonstrates the fundamentals of socket programming, full-duplex communication, multithreading for simultaneous sending and receiving, and object-oriented design.

The primary goal of this project was to understand how client-server communication works over TCP instead of relying on networking frameworks.

---

## 🚀 Features

- Real-time communication between a client and a server
- TCP socket-based communication
- Full-duplex messaging (both sides can send and receive simultaneously)
- Separate sender and receiver threads for uninterrupted communication
- Clean object-oriented architecture
- Message labels (`[YOU]`, `[CLIENT]`, `[SERVER]`) for better readability

---

## 📂 Project Structure

```
Java-TCP-Chat/
│
├── src/
│   ├── Client.java
│   ├── Server.java
│   ├── SenderThread.java
│   └── ReceiverThread.java
│
├── .gitignore
└── README.md
```

## 🧠 Concepts Covered

- Client-Server Architecture
- TCP Socket Programming
- Socket vs ServerSocket
- Blocking I/O
- InputStream & OutputStream
- BufferedReader & PrintWriter
- Java Threads
- Full-Duplex Communication
- Constructor Dependency Injection
- Object-Oriented Design Principles
- Separation of Responsibilities

---

## 🛠 Technologies Used

- Java
- Java Networking API (`java.net`)
- TCP Sockets
- Java Multithreading
- IntelliJ IDEA

---

## ▶️ How to Run

### 1. Compile the project

```bash
javac *.java
```

### 2. Start the Server

```bash
java Server
```

The server will start listening on port **6000**.

### 3. Start the Client

Open another terminal and run:

```bash
java Client
```

### 4. Start Chatting

Type messages from either terminal and they will be displayed on the opposite side.

---

## 💻 Example Output

### Server

```
Server Started...
Waiting for Client...
Client Connected Successfully!

[CLIENT] : Hello Server
[YOU] : Hello Client
[CLIENT] : How are you?
```

### Client

```
[YOU] : Hello Server
[SERVER] : Hello Client
[YOU] : How are you?
```

---

## 🏗 Architecture

```
               Client
                  │
          ┌───────┴────────┐
          │                │
   SenderThread     ReceiverThread
          │                │
          └────── Socket ──┘
                 TCP
                  │
          ┌───────┴────────┐
          │                │
   SenderThread     ReceiverThread
                  │
               Server
```

---

## 📌 Current Limitations

This application currently supports communication between **one client and one server**.

It is intended to demonstrate the fundamentals of TCP networking and full-duplex communication.

---

## 🚀 Future Improvements

- Support multiple clients
- Broadcast messages
- ClientHandler architecture
- Usernames
- Private messaging
- GUI using Python or JavaFX

---

## 📖 What I Learned

While building this project, I gained a deeper understanding of:

- How TCP connections are established
- How data flows through sockets
- Blocking vs non-blocking operations
- Why separate threads are needed for sending and receiving
- Designing reusable Java classes
- Structuring networking applications using OOP

---

## 👨‍💻 Author

**Abhishek H**

Built as a learning project to strengthen my understanding of Java Networking, Socket Programming, Multithreading, and Object-Oriented Design.