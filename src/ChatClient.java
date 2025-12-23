import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String SERVER_HOST = "127.0.0.1"; // or server IP
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your username: ");
        String userName = scanner.nextLine();

        try {
            Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
            System.out.println("Connected to chat server.");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Thread to listen for incoming messages (encrypted -> decrypt -> show)
            Thread listener = new Thread(() -> {
                String encryptedMsg;
                try {
                    while ((encryptedMsg = in.readLine()) != null) {
                        try {
                            String decrypted = EncryptionUtil.decrypt(encryptedMsg);
                            System.out.println(decrypted);
                        } catch (Exception e) {
                            System.out.println("[Error decrypting message]");
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            });
            listener.start();

            // Main thread: read from keyboard, encrypt, send
            System.out.println("Type your messages (type /exit to quit):");

            while (true) {
                String msg = scanner.nextLine();
                if (msg.equalsIgnoreCase("/exit")) {
                    socket.close();
                    break;
                }
                String fullMsg = userName + ": " + msg;
                try {
                    String encrypted = EncryptionUtil.encrypt(fullMsg);
                    out.println(encrypted);
                } catch (Exception e) {
                    System.out.println("Error encrypting message: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Could not connect to server: " + e.getMessage());
        }
    }
}
