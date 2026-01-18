# Java Socket Chat

A simple real-time chat application built with Java using socket programming. This project demonstrates client-server communication over TCP/IP sockets.

## 📋 Features

- **Real-time messaging** between client and server
- **TCP/IP socket communication** on port 2100
- **Bidirectional chat** - both client and server can send and receive messages
- **Simple command-line interface**
- **Clean exit** - type `end` to terminate the connection

## 🛠️ Requirements

- Java Development Kit (JDK) 8 or higher
- Terminal or Command Prompt access
- Basic understanding of networking concepts

## 📁 Project Structure

```
Java-socket-chat/
├── Server.java     # Server-side application
├── Client.java     # Client-side application
└── README.md       # Project documentation
```

## 🚀 How to Run

### Step 1: Compile the Java files

```bash
javac Server.java
javac Client.java
```

### Step 2: Start the Server (Terminal 1)

```bash
java Server
```

You should see:
```
Server Application is Running :)...
Server is Waiting for Client at Port Number 2100
```

### Step 3: Start the Client (Terminal 2)

```bash
java Client
```

You should see:
```
Client Application is Running :)...
Connection Established with Server..
Marvellous Chat Messenger Application Started...
```

### Step 4: Start Chatting!

1. **Client** types a message first and presses Enter
2. **Server** receives the message and displays it
3. **Server** types a reply and presses Enter
4. **Client** receives the reply
5. Type `end` in the client terminal to close the connection

## 💡 How It Works

### Server (`Server.java`)
- Creates a `ServerSocket` listening on port **2100**
- Waits for client connections using `accept()`
- Receives messages from the client using `BufferedReader`
- Sends messages to the client using `PrintStream`
- Closes the connection when the client disconnects

### Client (`Client.java`)
- Creates a `Socket` connection to `localhost:2100`
- Sends messages to the server using `PrintStream`
- Receives messages from the server using `BufferedReader`
- Terminates when user types `end`

## 🔧 Technical Details

- **Protocol:** TCP/IP
- **Port:** 2100
- **Host:** localhost (127.0.0.1)
- **Communication:** Stream-based I/O using BufferedReader and PrintStream

## 📝 Example Usage

**Server Terminal:**
```
Server Application is Running :)...
Server is Waiting for Client at Port Number 2100
Connection Established With the Client..
Marvellous Chat Messenger Application Started...
Client Says : Hello Server!
Enter the Message for the client..
Hi Client, how are you?
```

**Client Terminal:**
```
Client Application is Running :)...
Connection Established with Server..
Marvellous Chat Messenger Application Started...
Hello Server!
Server Says : Hi Client, how are you?
end
Thank you for Using the Marvellous Chat Application...
```

## ⚠️ Important Notes

- Always **start the server before the client**
- The server must be running and listening before the client attempts to connect
- Port 2100 must be available (not used by another application)
- Type `end` in the client to gracefully close the connection

## 🐛 Troubleshooting

### Connection Refused Error
**Problem:** `java.net.ConnectException: Connection refused`

**Solution:** Make sure the server is running before starting the client

### Port Already in Use
**Problem:** `java.net.BindException: Address already in use`

**Solution:** 
- Close any other applications using port 2100
- Wait a few seconds and try again
- Or change the port number in both files

## 🤝 Contributing

Feel free to fork this repository and submit pull requests for any improvements!

## 📄 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

Created as part of Java networking practice and learning socket programming.

---

**Happy Chatting!** 💬
