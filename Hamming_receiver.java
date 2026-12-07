import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Hamming_receiver {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Received Data (in binary): ");
        String receivedDataStr = scanner.nextLine();
        scanner.close();

        List<Integer> receivedBits = new ArrayList<>();
        receivedBits.add(null);

        for (char bit : receivedDataStr.toCharArray()) {
            receivedBits.add(Character.getNumericValue(bit));
        }

        int totalLength = receivedBits.size() - 1;

        List<Integer> redundantPositions = new ArrayList<>();
        int rCount = 0;

        while ((1 << rCount) <= totalLength) {
            redundantPositions.add(rCount);
            rCount++;
        }

        Map<Integer, List<Integer>> parityMap = new HashMap<>();

        for (int k : redundantPositions) {
            parityMap.put(k, new ArrayList<>());
        }

        for (int currentPos = 1; currentPos <= totalLength; currentPos++) {
            for (int k : redundantPositions) {
                int parityPosition = (1 << k);

                if ((currentPos & parityPosition) != 0) {
                    parityMap.get(k).add(currentPos);
                }
            }
        }

        int errorPosition = 0;

        for (int k : parityMap.keySet()) {
            int paritySum = 0;

            for (int pos : parityMap.get(k)) {
                paritySum += receivedBits.get(pos);
            }

            if (paritySum % 2 != 0) {
                errorPosition += (1 << k);
            }
        }

        if (errorPosition == 0) {
            System.out.println("No error detected in the received data.");
            System.out.println("Corrected Data: " + getCorrectedData(receivedBits));

        } else {
            System.out.println("Error detected at position: " + errorPosition);

          
            receivedBits.set(
                errorPosition,
                1 - receivedBits.get(errorPosition)
            );

            System.out.print("Corrected Codeword: ");
            for (int i = 1; i <= totalLength; i++) {
                System.out.print(receivedBits.get(i));
            }
            System.out.print("\n");
            System.out.println();

            System.out.println(
                "Corrected Original Data: " + getCorrectedData(receivedBits)
            );
            System.out.print("\n");
        }
    }


    private static String getCorrectedData(List<Integer> bits) {

        StringBuilder data = new StringBuilder();

        for (int i = 1; i < bits.size(); i++) {

       
            if ((i & (i - 1)) != 0) {
                data.append(bits.get(i));
            }
        }

        return data.toString();
    }
}