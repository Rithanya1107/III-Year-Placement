import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 12345;
        String savePath = "received_file.txt";

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server waiting for connection on port " + port);
            while (true) {
                try (Socket socket = serverSocket.accept();
                     DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                     FileOutputStream fileOutputStream = new FileOutputStream(savePath)) {
                    System.out.println("Connection established. Receiving file...");
                    long fileSize = dataInputStream.readLong();
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    long totalBytesReceived = 0;
                    while ((bytesRead = dataInputStream.read(buffer)) != -1) {
                        fileOutputStream.write(buffer, 0, bytesRead);
                        totalBytesReceived += bytesRead;
                        double progress = (totalBytesReceived / (double) fileSize) * 100;
                        System.out.printf("File received: %.2f%%\n", progress);
                        if (totalBytesReceived >= fileSize) break;
                    }
                    System.out.println("File received and saved as: " + savePath);
                    System.out.println("Connection closed.");
                } catch (IOException e) {
                    System.err.println("Error handling client: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
