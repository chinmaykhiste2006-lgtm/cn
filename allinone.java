import java.util.Scanner;

public class allinone {
    
   public static Scanner sc = new Scanner(System.in);
   
public static void main(String[] args) {
      
    System.out.println("Enter the universal string of bits to be encoded: ");
    String bytes = sc.nextLine();

    System.out.println("Enter the encoding method (0 for UNRZ, 1 for RZ-i, 2 for RZ-l, 3 for Manchester, 4 for Differential Manchester, 5 for bi encoding): ");
    int choice = sc.nextInt();

    switch(choice){
        case 0:
            unrz.main(new String[]{bytes}); 
            break;
        case 1:
            pnrzi.main(new String[]{bytes});
            break;
        case 2:
            bnrz.main(new String[]{bytes});
            break;
        case 3:
            manchesters.main(new String[]{bytes});
            break;
        case 4:
            diffmanchesters.main(new String[]{bytes});
            break;
        case 5:
            
            bienc.main(new String[]{bytes});
            break;
        default:
            System.out.println("Invalid choice!");
    }

}
}