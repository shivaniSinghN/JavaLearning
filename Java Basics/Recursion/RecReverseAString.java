public class RecReverseAString{
    public static void main(String[] args) {
        String str = "SHIVANI";
        
        String op = reverseM(str);
        System.out.println("output " + op);

    }

    public static String reverseM(String str){
        int len = str.length();
        if(len < 1) return str;
        char ch = str.charAt(len-1);
        str = str.substring(0, len-1);

        return ch + reverseM(str);
        
    }

   
}