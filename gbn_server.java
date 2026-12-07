import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class gbn_server {
    
    private static final int PORT = 3333;
    private static final int ERROR_CHANCE_PERCENT = 25; 

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("--- Go-Back-N Receiver Waiting for Connection ---");
        Socket socket = serverSocket.accept();
        
        DataInputStream din = new DataInputStream(socket.getInputStream());
        DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
        Random random = new Random();

        int expectedSequence = 0;

        while (true) {
            String rawData = din.readUTF();
            
           
            int colonIndex = rawData.indexOf(":");
            int receivedSeq = Integer.parseInt(rawData.substring(0, colonIndex));
            String message = rawData.substring(colonIndex + 1);

            if (message.equals("stop")) {
                break;
            }

           
            if (random.nextInt(100) < ERROR_CHANCE_PERCENT) {
                System.out.println("[Simulation] Dropping Frame " + receivedSeq + " to simulate loss.");
                continue; 
            }

            System.out.println("Incoming -> Frame: " + receivedSeq + " | Expected: " + expectedSequence);

            if (receivedSeq == expectedSequence) {
                System.out.println("   [Accept] Frame " + receivedSeq + " is valid. Processing data...");
                System.out.println("   [ACK Sent] ACK" + expectedSequence);
                
                dout.writeUTF("ACK" + expectedSequence);
                dout.flush();
                expectedSequence++; 
            } else {
                System.out.println("   [Reject] Out-of-order frame " + receivedSeq + "! Discarding.");
               
                if (expectedSequence > 0) {
                    System.out.println("   [ACK Sent] Resending cumulative ACK" + (expectedSequence - 1));
                    dout.writeUTF("ACK" + (expectedSequence - 1));
                    dout.flush();
                }
            }
        }

        System.out.println("\nTransmission finished cleanly. Tearing down connection.");
        din.close();
        dout.close();
        socket.close();
        serverSocket.close();
    }
}
