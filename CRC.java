import java.util.Scanner;

public class CRC {
    
    public static int calculateXorRemainder(int dividend, int divisor) {
        int divisorLen = Integer.SIZE - Integer.numberOfLeadingZeros(divisor);
        int dividendLen = Integer.SIZE - Integer.numberOfLeadingZeros(dividend);
        
        int remainder = dividend;

        for (int i = dividendLen - divisorLen; i >= 0; i--) {
            if (((remainder >> (i + divisorLen - 1)) & 1) == 1) {
                remainder ^= (divisor << i);
            }
        }
        return remainder;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

 
        System.out.print("Enter the Data (in binary): ");
        String dividendStr = scanner.nextLine();
        
        System.out.print("Enter the divisor (in binary): ");
        String divisorStr = scanner.nextLine();
    
        int zerosToAppend = divisorStr.length() - 1;
        
        StringBuilder paddedDividendBuilder = new StringBuilder(dividendStr);
        for (int i = 0; i < zerosToAppend; i++) {
            paddedDividendBuilder.append("0");
        }
        String paddedDividendStr = paddedDividendBuilder.toString();
        
        int dividend = Integer.parseInt(paddedDividendStr, 2);
        int divisor = Integer.parseInt(divisorStr, 2);

        int remainder = calculateXorRemainder(dividend, divisor);

        int transmittedData = dividend + remainder;
        int retrievedData = transmittedData >>> zerosToAppend;
        
        System.out.println("\n>>> SENDER GENERATED CODEWORD: " + Integer.toBinaryString(transmittedData));
        System.out.println("(Copy the codeword above to paste into the receiver input below)\n");

       
        System.out.print("Enter the Received Data (in binary): ");
        String receivedDataStr = scanner.nextLine();
        int receivedData = Integer.parseInt(receivedDataStr, 2);
        scanner.close();
       

        int finalRemainder = calculateXorRemainder(receivedData, divisor);

        System.out.println("\n--- CRC Results --- \n");
        System.out.println("Real Data:        " + dividendStr + "\n");
        System.out.println("Transmitted Code: " + Integer.toBinaryString(transmittedData) + "\n");
        System.out.println("Received Code:    " + Integer.toBinaryString(receivedData) + "\n");
        System.out.println("Retrieved Data:   " + Integer.toBinaryString(retrievedData) + "\n");

        
        if (finalRemainder == 0) {
            System.out.println("\nThe data is valid. No errors detected.");
        } else {
            System.out.println("\nThe data is invalid. Errors detected.");
        }
    }
}
