import java.io.*;
import java.net.*;

public class UDPReceiver {
    private static final int PORT = 4444;
    private static final int BUFFER_SIZE = 4096;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Receiver is listening on port " + PORT + "...");

            
            byte[] metaBuffer = new byte[BUFFER_SIZE];
            DatagramPacket metaPacket = new DatagramPacket(metaBuffer, metaBuffer.length);
            socket.receive(metaPacket);

            String fileName = new String(metaPacket.getData(), 0, metaPacket.getLength()).trim();
            System.out.println("Receiving file: " + fileName);

            
            File outputFile = new File("received_" + fileName);
            FileOutputStream fos = new FileOutputStream(outputFile);

            
            byte[] dataBuffer = new byte[BUFFER_SIZE];
            int totalBytesReceived = 0;

            while (true) {
                DatagramPacket dataPacket = new DatagramPacket(dataBuffer, dataBuffer.length);
                socket.receive(dataPacket);

                
                String marker = new String(dataPacket.getData(), 0, dataPacket.getLength());
                if (marker.equals("EOF")) {
                    System.out.println("\n[Success] File transfer complete!");
                    break;
                }

                
                fos.write(dataPacket.getData(), 0, dataPacket.getLength());
                totalBytesReceived += dataPacket.getLength();
                System.out.print("Received " + totalBytesReceived + " bytes...\t");
            }

            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
