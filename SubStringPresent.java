public class SubStringPresent{
    public static void main(String[] args) {
        String str1 = "abababab";
        String str2 = "abab";
        int j = 0;
        int count = 0;
        boolean flag = false;

        for(int i = 0; i <str1.length(); i++){
            if(j< str2.length() && (str1.charAt(i) == str2.charAt(j))){
                j++; 
                if(j == str2.length()){
                    flag = true;
                    count ++;
                    j = 0;
                }
        }else{
            j = 0;
        }
        }

        if(flag == true){
            System.out.println("Substring present ::: count ::: " + count);
        }else{
            System.out.println("Not present");
        }
        
    }
}