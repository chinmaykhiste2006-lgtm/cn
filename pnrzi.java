import java.util.ArrayList;
import java.util.List;

public class pnrzi {

     public  String bytes;

     public pnrzi(String bytes) {
        this.bytes = bytes;
   }
    public static void main(String[] args){

           String bytes = args.length > 0 ? args[0] : "01101";

        List<String> pattern = new ArrayList<>();

        for(int i=0;i<bytes.length();i++){

            if(bytes.charAt(i) == '0' && i == 0){

                pattern.add("--");
            }

           else if(bytes.charAt(i) == '1' && i == 0){

                pattern.add("__");
            }


            if(bytes.charAt(i) == '1' && i != 0){
            if(pattern.get(pattern.size() -1) == "--"){
                    pattern.add("__");
                }

                else if(pattern.get(pattern.size() -1) == "__"){
                    pattern.add("--");
                }
            }
            else if(bytes.charAt(i) == '0' && i != 0){             
                    pattern.add(pattern.get(pattern.size() -1));

            }
            
        }

        for(String s : pattern){
            System.out.print(s);
        }
    }
}
