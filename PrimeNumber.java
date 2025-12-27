public class PrimeNumber{
    public static void main(String[] args) {
        int i = 1;
        boolean flag = false;
        for(int j = 2; j<i; j++){
            if(i%j == 0){
                flag = true;
                break;
            }
        }
        if(flag == true || i == 1){
            System.out.println("Not Prime");
        }else{
            System.out.println("Is Prime");
        }

        
    }
}