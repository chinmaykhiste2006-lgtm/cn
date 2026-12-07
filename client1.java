import java.io.*;
import java.net.*;

public class client1 {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("127.0.0.1", 3333);
        

        s.setSoTimeout(3000);

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int sequence = 0;

        while (true) {
            System.out.print("\nEnter message: ");
            String message = br.readLine();
            String frame = sequence + ":" + message;

            boolean ackReceived = false;


            while (!ackReceived) {
                try {
                    System.out.println("Sending: " + frame);
                    dout.writeUTF(frame);
                    dout.flush();

                   
                    String ack = din.readUTF();
                    System.out.println("Received: " + ack);

                    if (ack.equals("ACK" + sequence)) {
                        System.out.println("ACK correct!");
                        sequence = 1 - sequence; 
                        ackReceived = true;    
                    } else {
                        System.out.println("Wrong ACK received. Retransmitting...");
                    }
                } catch (SocketTimeoutException e) {
                    System.out.println("[Timeout] No ACK received within 3 seconds! Retransmitting frame...");
                }
            }

            if (message.equals("stop")) {
                break;
            }
        }

        din.close();
        dout.close();
        s.close();
        System.out.println("Client closed.");
    }
}
