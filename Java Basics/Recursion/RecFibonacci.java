public class RecFibonacci{
    public static void main(String[] args) {
        int n = 4;
        int op = fibonacci(n);
        System.out.println("Output :: " + op);
    }

    public static int fibonacci(int n){
        if ( n == 1 || n == 2) return 1;
        return fibonacci(n-1) + fibonacci(n-2);
    }
}


// 1, 1, 2, 3, 5, 8, 13, 21, 34

