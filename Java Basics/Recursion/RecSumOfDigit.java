public class RecSumOfDigit{
    public static void main(String[] args) {
        int digit = 1;
       int op = sumOfDigit(digit);
       System.out.println("output : "+ op);
    }

    public static int sumOfDigit(int num){
        if(num == 0) return 0;
        return  sumOfDigit(num/10) + (num%10);
    }
}