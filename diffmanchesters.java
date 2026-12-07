import java.util.ArrayList;
import java.util.List;

public class diffmanchesters {

     public  String bytes;

        public diffmanchesters(String bytes) {
        this.bytes = bytes;
   }
   
    public static void main(String[] args){

          String bytes = args.length > 0 ? args[0] : "01101";

        List<String> pattern = new ArrayList<>();

        for(int i=0;i<bytes.length();i++){

            if(bytes.charAt(i) == '0' && i == 0){

                pattern.add("_|-");
            }

           else if(bytes.charAt(i) == '1' && i == 0){

                pattern.add("-|_");
            }


            if(bytes.charAt(i) == '1' && i != 0){
            if(pattern.get(pattern.size() -1) == "-|_"){
                    pattern.add("_|-");
                }

                else if(pattern.get(pattern.size() -1) == "_|-"){
                    pattern.add("-|_");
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
