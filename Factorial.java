public class Factorial{
    public static void main(String[] args) {
        int n = 8;
        int j = 1;
        for(int i = 1; i <= n; i++){
            j = i *j;
        }
        System.out.println("Value returned " + j);
    }
}