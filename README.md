# Secure Multi-Client Chat Application (Java)

A secure real-time chat application developed using Core Java that enables encrypted communication between multiple clients over TCP sockets. The application implements end-to-end encryption (E2EE) using AES, ensuring message confidentiality and secure data transmission.

## Features
- Multi-client real-time chat
- End-to-end encrypted messaging (AES-128)
- TCP socket-based communication
- Multi-threaded server architecture
- Secure client-server communication
- Base64 encoded encrypted data transfer

## Technologies Used
- Java (JDK 8+)
- Socket Programming (TCP/IP)
- Multithreading
- Java Cryptography Architecture (AES)
- Base64 Encoding
- Client-Server Architecture

## Project Structure
src/
├── ChatServer.java
├── ChatClient.java
└── EncryptionUtil.java


## How to Run
1. Compile all files:
2. Start the server:
3. Start clients in separate terminals:



## Security
- Messages are encrypted at the client side.
- Server does not decrypt or inspect message content.
- Only intended recipients decrypt messages.

## Future Enhancements
- GUI using JavaFX
- RSA-based key exchange
- File sharing
- Chat history persistence

## Author
Mohd Yasir
