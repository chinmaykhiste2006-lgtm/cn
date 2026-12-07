public class manchesters {

     public  String bytes;

     public manchesters(String bytes) {
        this.bytes = bytes;
   }
     public static void main(String[] args) {
           String bytes = args.length > 0 ? args[0] : "01101";

        for (char bit : bytes.toCharArray()) {
            if (bit == '0') {
                System.out.print("-|_");
            } else {
                System.out.print("_|-");
            }
        }
    }
}
