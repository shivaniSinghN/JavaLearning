public class Patterns{

    public static void main(String[] args) {
        pattern8();
        
    }

    static void Pattern1(){
        for(int i =0; i <5; i++){
            for(int j = 5-i; j>0; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void Pattern2(){
        for(int i =0; i<5; i++){
            for(int j = 1; j<=i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }


    static void Pattern3(){
        for(int i =0; i<5; i++){
            for(int j = 1; j<=i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void Pattern4(){
        for(int i =0; i <5; i++){
            for(int j = 0; j<i+1; j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    static void Pattern5(){
        for(int i = 0; i<5;i++){
            for(int j = 4-i;j>0; j--){
                System.out.print(" ");
            }
            for(int j = 0;j<=i; j++){
                System.out.print("*");
            }
            for(int j = 0;j<i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void Pattern6(){
        int n = 10;
        for(int i =0; i <n; i++){
            for(int j = 0;j<i;j++){
                System.out.print(" ");
            }
            for(int j = 0;j<=(n-3)-i;j++){
                System.out.print("*");
            }
            for(int j= 0; j<=(n-4)-i;j++){
                System.out.print("*");
            }
            System.out.println();

        }
    }

    static void Pattern7(){
        for(int i = 0; i <5;i++){
            for(int j = 1; j<=i+1;j++){
                System.out.print(j%2);
            }


            System.out.println();
        }
    }

    static  void pattern8(){
        for(int i = 0; i<5;i++){
            for(int j = 4-i;j>0; j--){
                System.out.print(" ");
            }
            for(int j = 0;j<=i; j++){
                System.out.print("*");
            }
            for(int j = 0;j<i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
         for(int i =0; i <4; i++){
            for(int j = 0;j<=i;j++){
                System.out.print(" ");
            }
            for(int j = 0;j<=3-i;j++){
                System.out.print("*");
            }
            for(int j= 0; j<=2-i;j++){
                System.out.print("*");
            }
            System.out.println();

        }
    }
}