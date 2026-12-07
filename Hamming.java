import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Hamming {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Data (in binary): ");
        String dataStr = scanner.nextLine();
        scanner.close();

      
        List<Integer> dataBits = new ArrayList<>();
        dataBits.add(null); 

        int dataPointer = 0;
        int p = 1;

        if(dataStr.length() <= 2){
            System.out.println("Data length should be greater than 2 bits.");
            return;
        }

        while (dataPointer < dataStr.length()) {
            if ((p & (p - 1)) == 0) {
                dataBits.add(0); 
            } else {
                dataBits.add(Character.getNumericValue(dataStr.charAt(dataPointer)));
                dataPointer++;
            }
            p++;
        }


        int totalLength = dataBits.size() - 1;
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


        for (int k : parityMap.keySet()) {
            int calculatedParity = parityMap.get(k).stream()
                    .mapToInt(dataBits::get)
                    .reduce(0, (a, b) -> a ^ b);      

            int parityPosition = (1 << k);
            dataBits.set(parityPosition, calculatedParity);
            
            System.out.println("Parity bit r[" + k + "] at position " + parityPosition + " set to: " + calculatedParity);
        }

      
        System.out.print("\n>>> SENDER GENERATED CODEWORD: ");
        for (int i = 1; i <= totalLength; i++) {
            System.out.print(dataBits.get(i));
        }
        System.out.println();
        System.out.println("Databits before" + dataStr.length());
        System.out.println("Databits after" + (dataBits.size() - 1));
        
    }
}
