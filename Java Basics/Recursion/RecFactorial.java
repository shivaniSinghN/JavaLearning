public class RecFactorial{
        public static void main(String[] args) {
        int opp = factorialNum(7);
        System.out.println("reqired factorial : " + opp);
    }

    static int factorialNum(int num){
        if (num == 1) return 1;
        return num * factorialNum(num-1);
    }
}

// 1. why required two variables?
// 2. 