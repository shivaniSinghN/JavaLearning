
import java.util.HashMap;

public class SubStringPresent{
    public static void main(String[] args) {
        String str1 = "cabababab";
        String str2 = "abab";
        int j = 0;
        int count = 0;
        boolean flag = false;

        // for(int i = 0; i <str1.length(); i++){
        //     if(j< str2.length() && (str1.charAt(i) == str2.charAt(j))){
        //         j++; 
        //         if(j == str2.length()){
        //             flag = true;
        //             count ++;
        //             j = 0;
        //         }
        // }else{
        //     j = 0;
        // }
        // }

        // if(flag == true){
        //     System.out.println("Substring present ::: count ::: " + count);
        // }else{
        //     System.out.println("Not present");
        // }
        String word = "";

        HashMap<String,Integer> map = new HashMap<>();

        for(int i =0; i<str1.length();i++){
            if(str1.charAt(i)== str2.charAt(0)){
                for(int k =0; k< str2.length(); k++){
                    if(k+i<str1.length()){
                    
                        word = word + str1.charAt(k+i);
                        System.out.println("bef" + word );
                        if(word.equals(str2)){
                            count++;
                            System.out.println("word required "+ word);
                            word = "";
                            break;

                        }
                       
                    

                }
            }
            }
        }
        System.out.println("Substring present ::: count ::: " + count);
        
    }
}