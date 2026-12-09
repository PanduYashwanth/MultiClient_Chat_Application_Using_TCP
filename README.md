#Multi-Client Chat Application Using TCP

Overview

The Multi-Client Chat Application Using TCP is a real-time messaging application developed using Java Socket Programming. It allows multiple clients to connect to a central server and communicate with each other over a network.

The application uses Transmission Control Protocol (TCP) to ensure reliable and ordered message delivery. Java Multithreading is implemented on the server side to handle multiple client connections simultaneously, while Java Swing provides a simple graphical user interface for users.

This project demonstrates the practical implementation of computer networking concepts such as socket programming, client-server architecture, TCP communication, and concurrent processing.

Objectives

- To develop a real-time chat application supporting multiple clients.
- To establish communication between clients using TCP sockets.
- To ensure reliable and ordered message transmission.
- To implement multithreading for handling multiple client connections.
- To develop a user-friendly chat interface using Java Swing.
- To understand client-server communication and network programming.

Technologies Used

- Programming Language: Java
- Networking: TCP/IP, Socket Programming
- GUI: Java Swing
- Concepts: Client-Server Architecture, Multithreading, Input/Output Streams

Features

- Multiple clients can connect to a single server.
- Real-time message broadcasting between connected clients.
- Reliable communication using TCP.
- Separate thread handling for each client.
- User identification through usernames.
- Notifications when users join or leave the chat.
- Simple graphical chat interface using Java Swing.
- Supports client disconnection using the "exit" command.

Project Architecture

The application follows a Client-Server Architecture.

1. Server: Creates a server socket and listens for incoming client connections on port 12345.
2. Client: Connects to the server using its IP address and port number.
3. Client Handler: A separate thread manages communication with each connected client.
4. Message Broadcasting: Messages received by the server are forwarded to other connected clients.
5. GUI: Java Swing provides the interface for sending and receiving messages.

Project Structure

Multi-Client-Chat-Application-Using-TCP/
│
├── ChatServer.java
├── ChatClient.java
├── README.md
└── screenshots/
    ├── server-output.png
    ├── client-1.png
    ├── client-2.png
    └── client-disconnection.png

How to Run the Project

Prerequisites

- Java Development Kit (JDK) installed.
- Any Java IDE or Command Prompt.
- Basic knowledge of Java.

Step 1: Clone the Repository

git clone https://github.com/your-username/Multi-Client-Chat-Application-Using-TCP.git

Step 2: Navigate to the Project Directory

cd Multi-Client-Chat-Application-Using-TCP

Step 3: Compile the Java Files

javac ChatServer.java ChatClient.java

Step 4: Start the Server

Open the first terminal and execute:

java ChatServer

The server starts listening on port 12345.

Step 5: Start the Clients

Open separate terminals and execute:

java ChatClient

Run the client command multiple times to connect multiple users.

Step 6: Start Chatting

- Enter a username when prompted.
- Send messages through the chat window.
- Messages are broadcast to other connected clients.
- Type "exit" to leave the chat.

Key Concepts Implemented

1. TCP (Transmission Control Protocol)

Provides reliable, connection-oriented communication and ensures ordered delivery of data.

2. Socket Programming

Establishes communication between the server and clients using Java networking APIs.

3. Multithreading

Allows the server to handle multiple clients concurrently by creating a separate thread for each client.

4. Client-Server Architecture

The server manages client connections and coordinates message communication.

5. Java Swing

Provides a graphical interface for sending and receiving messages.

Expected Output

The application demonstrates:

- Successful server initialization.
- Multiple client connections.
- Username identification.
- Real-time message exchange.
- User join and leave notifications.
- Successful client disconnection.

Learning Outcomes

Through this project, we gained practical knowledge of:

- TCP-based network communication.
- Java Socket Programming.
- Multithreaded server implementation.
- Client-server architecture.
- Input and Output Streams.
- Real-time message broadcasting.
- GUI development using Java Swing.

Future Enhancements

- Private messaging between users.
- Group chat rooms.
- Message history storage.
- User authentication and login.
- File sharing between clients.
- Improved GUI design.
- Encryption for secure communication.

Conclusion

The Multi-Client Chat Application Using TCP successfully demonstrates reliable real-time communication between multiple clients using Java Socket Programming. By implementing TCP sockets, multithreading, and Java Swing, the project provides a practical understanding of computer networking concepts and client-server communication.
