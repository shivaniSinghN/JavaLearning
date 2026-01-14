public class substring{
public static void main(String[] args){

    boolean stat = isPalindrome(",; W;:GlG:;l ;,");
    System.out.println("final status : " + stat);

}



public static boolean isPalindrome(String s) {
       String newWord = "";
        boolean status = true;
        
        newWord = s.replaceAll("[^a-zA-Z0-9]", "");
        newWord = newWord.toLowerCase();
        System.out.println(newWord);
        int j = 0;
        int l = newWord.length()-1;
         while(j<l){
            if(newWord.charAt(j) == newWord.charAt(l)){
                status = true;
            }else{
                status = false;
                break;
            }
            j++;
            l--;
         }
         return status;
        
    
    }

}