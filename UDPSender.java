import java.io.*;
import java.net.*;
import java.util.Scanner;

public class UDPSender {
    private static final int PORT = 4444;
    private static final int BUFFER_SIZE = 4096;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Receiver IP Address (e.g., 127.0.0.1): ");
        String targetIP = scanner.nextLine();
        
        System.out.print("Enter full path of file to send: ");
        String filePath = scanner.nextLine();
        scanner.close();

        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Error: File does not exist!");
            return;
        }

        try (DatagramSocket socket = new DatagramSocket();
             FileInputStream fis = new FileInputStream(file)) {
            
            InetAddress receiverAddress = InetAddress.getByName(targetIP);

            
            String fileName = file.getName();
            byte[] metaData = fileName.getBytes();
            DatagramPacket metaPacket = new DatagramPacket(metaData, metaData.length, receiverAddress, PORT);
            socket.send(metaPacket);
            System.out.println("Sent metadata: " + fileName);

            
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesRead;
            int totalBytesSent = 0;

            while ((bytesRead = fis.read(buffer)) != -1) {
                DatagramPacket dataPacket = new DatagramPacket(buffer, bytesRead, receiverAddress, PORT);
                socket.send(dataPacket);
                totalBytesSent += bytesRead;
                System.out.print("Sent " + totalBytesSent + " bytes...\t");
                
                
                Thread.sleep(2); 
            }

            
            byte[] eofData = "EOF".getBytes();
            DatagramPacket eofPacket = new DatagramPacket(eofData, eofData.length, receiverAddress, PORT);
            socket.send(eofPacket);
            
            System.out.println("\n[Success] File sent completely.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
