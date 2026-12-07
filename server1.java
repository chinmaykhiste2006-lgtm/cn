import java.io.*;
import java.net.*;
import java.util.Random;

public class server1 {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(3333);
        System.out.println("Server waiting for connection...");
        Socket s = ss.accept();

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
        Random random = new Random();

        int expectedSequence = 0;

        while (true) {
            String data = din.readUTF();
            

            if (random.nextInt(100) < 30) {
                System.out.println("[Simulation] Frame corrupted/lost in transit. Ignoring...");
                continue; 
            }

            int receivedSequence = Integer.parseInt(data.substring(0, 1));
            String message = data.substring(2);

            System.out.println("Received: " + message + " | Sequence: " + receivedSequence);

            if (receivedSequence == expectedSequence) {
                System.out.println("-> Correct frame. Sending ACK" + expectedSequence);
                dout.writeUTF("ACK" + expectedSequence);
                dout.flush();
                expectedSequence = 1 - expectedSequence; 
            } else {
                System.out.println("-> Duplicate frame detected. Resending ACK" + (1 - expectedSequence));
                dout.writeUTF("ACK" + (1 - expectedSequence));
                dout.flush();
            }

            if (message.equals("stop")) {
                break;
            }
        }

        din.close();
        dout.close();
        s.close();
        ss.close();
        System.out.println("Server closed.");
    }
}
