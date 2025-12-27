public class Palindrome{
    public static void main(String[] args) {
       String str = "naman";
       int i = 0;
       int l = str.length() - 1;
       //System.err.println("print : " + str.charAt(0));
       
       while (i<l) { 
        if(str.charAt(i)== str.charAt(l)){
            System.err.println("is palindrome");
        }else{
            System.err.println("Not palindrome");
        }
        i++;
        l--;
       }

    }
}