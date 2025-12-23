import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    private static final int PORT = 5000;
    // List of all client output streams
    private static final Set<PrintWriter> clientWriters = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {
        System.out.println("Secure Chat Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket);

                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                clientWriters.add(out);

                // Handle this client on a new thread
                Thread t = new Thread(new ClientHandler(clientSocket, out));
                t.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Broadcast to all connected clients
    public static void broadcast(String message) {
        synchronized (clientWriters) {
            for (PrintWriter writer : clientWriters) {
                writer.println(message);
            }
        }
    }

    // Inner class to handle client
    private static class ClientHandler implements Runnable {

        private Socket socket;
        private PrintWriter out;

        public ClientHandler(Socket socket, PrintWriter out) {
            this.socket = socket;
            this.out = out;
        }

        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()))) {

                String msg;
                while ((msg = in.readLine()) != null) {
                    // IMPORTANT: msg is already ENCRYPTED.
                    // Server does NOT decrypt it. Just forwards.
                    ChatServer.broadcast(msg);
                }

            } catch (IOException e) {
                System.out.println("Client disconnected: " + socket);
            } finally {
                try {
                    socket.close();
                } catch (IOException ignored) {}
                clientWriters.remove(out);
            }
        }
    }
}
