import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class gbn_client {
    
     private static final int WINDOW_SIZE = 4;
    private static final int TIMEOUT_MS = 3000;
    private static final int PORT = 3333;

    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("127.0.0.1", PORT);
        DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
        DataInputStream din = new DataInputStream(socket.getInputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("--- Go-Back-N Sender Started ---");
        System.out.println("Window Size: " + WINDOW_SIZE);
        System.out.print("Enter total number of frames to send: ");
        int totalFrames = Integer.parseInt(br.readLine());

        
        String[] frames = new String[totalFrames];
        for (int i = 0; i < totalFrames; i++) {
            frames[i] = "FrameData_" + i;
        }

       
        socket.setSoTimeout(500); 

        int base = 0; 
        int nextSeqNum = 0; 
        long timerStart = 0;
        boolean timerRunning = false;

        while (base < totalFrames) {
            
            while (nextSeqNum < base + WINDOW_SIZE && nextSeqNum < totalFrames) {
                String framePayload = nextSeqNum + ":" + frames[nextSeqNum];
                System.out.println("[Sending] " + framePayload);
                dout.writeUTF(framePayload);
                dout.flush();

                if (base == nextSeqNum) {
                    timerStart = System.currentTimeMillis();
                    timerRunning = true;
                }
                nextSeqNum++;
            }

            
            try {
                if (din.available() > 0) {
                    String ackStr = din.readUTF();
                    int ackNum = Integer.parseInt(ackStr.substring(3));
                    System.out.println("[Received] " + ackStr);

                   
                    if (ackNum >= base) {
                        base = ackNum + 1;
                        if (base == nextSeqNum) {
                            timerRunning = false; 
                        } else {
                            timerStart = System.currentTimeMillis(); 
                        }
                    }
                }
            } catch (SocketTimeoutException e) {
                
            }

           
            if (timerRunning && (System.currentTimeMillis() - timerStart > TIMEOUT_MS)) {
                System.out.println("\n[TIMEOUT] Frame " + base + " expired! Going back to sequence " + base + "\n");
                nextSeqNum = base; 
                timerStart = System.currentTimeMillis();
            }

           
            Thread.sleep(50);
        }

        // Send a termination frame
        dout.writeUTF("-1:stop");
        dout.flush();

        System.out.println("\nAll frames sent and acknowledged successfully.");
        din.close();
        dout.close();
        socket.close();
    }
}
