import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 12345;
        String filePath = "sample.txt";

        System.out.println("Connecting to server...");
        try (Socket socket = new Socket(serverAddress, port);
             FileInputStream fileInputStream = new FileInputStream(filePath);
             DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream())) {

            System.out.println("Connected - Sending file: " + filePath);

            long fileSize = new File(filePath).length();
            dataOutputStream.writeLong(fileSize);

            byte[] buffer = new byte[4096];
            int bytesRead;
            long totalBytesSent = 0;
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                dataOutputStream.write(buffer, 0, bytesRead);
                totalBytesSent += bytesRead;
                double progress = (totalBytesSent / (double) fileSize) * 100;
                System.out.printf("File Recieved: %.2f%%\n", progress);
            }

            System.out.println("Recieved File Successfully");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
