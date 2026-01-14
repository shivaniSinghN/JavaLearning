public class RecPalidrome{
    public static void main(String[] args) {
        String str = "naman";
        int i = 0;
        int j = str.length() - 1;
        boolean output = palindrome(str, i, j);
        System.out.println("output : " + output);
        
    }

    static boolean palindrome(String str, int i, int j){ 
        if(i == j) return true;
        if(str.charAt(i)!=str.charAt(j)) 
        return false;
        return palindrome(str, i+1, j-1);
    }
}