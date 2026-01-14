
import java.util.HashMap;


public class Main{
    public static void main(String[] args){

        System.out.println("My name is shivani");

        // varaiables

        String str = "Shivani";
        int num = 9;
        char ch = 'A';
        float val = 10.99f; //we need to add f in float var as in java, integers are by default consider as data type - double
        double d = 99999.7890;
        boolean b = false;

        System.out.println("Print String : " + str);

        str = "Saurav";
        str += "raj";
        System.out.println("changed string : " + str);

        String str2 = str.concat("Shivani"); //Example of string immuatable nature 
        System.out.println("Str : " + str + " and str2 : "+ str2);

        final int a = 9;
        //a = 10;   //example of variable with final keyword cant be re assigned (read only)
        System.out.println("new int : "+ a);

        //Type Casting 

        //Narrow casting (manual casting)

        double de = 78.908;
        int in = (int) de;
        System.out.println("Narrow casting output :: "+ in);

        //Example of Modulas
        System.out.println("Modulas : " + 99%10);

        int j = 7;
        int k = 7;
        //Example of increment operator
        System.out.println("increment operator for j :" + j++); 
        System.out.println("increment operator for k :" + ++k);

        System.out.println("increment operator for j :" + j++);
        //k = k + 10;
        k += 10;
        System.out.println(k);

        //String comparison
        String one = "Shiv";
        String two = "Shiv";

        if(one.equals(two)){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Not equal");
        }

        //concatination of string

        int i1 = 10;
        String str11 = "20";
    
        System.out.println("String concatinaltion " + str11+i1);

        //Maths

        System.out.println("min : " + Math.min(7,9));
        System.out.println("Max : " + Math.max(8,99));
        System.out.println("Squar root " + Math.sqrt(49) );

        //ternary operator

        int age = 30;

        System.out.println(age >= 30 ? "Saurav is Hot" : "Saurav is young");

        //nested ternary operator

        System.out.println(age >= 20 ? 15 <= age && age <= 30 ? "too young" : "right" :"old");

        //switch

        int day = 9;

        switch(day){
            case 1: System.out.println("Monday");
            break;
            case 2: System.out.println("Tuesday");
            break;
            default : System.out.println("Incorrect");
            break;
        }

        //Continue statement 
        for (int i = 0; i < 10; i++) {
            if (i == 4) {
              continue; // its break one iteration of the loop
             }
        System.out.println(i);
        }

        //arrays

        String[] arr = {"shivani", "saurav", "nidhi"};

        // multi dimentional array

        int[][] myNumbers = { {1, 4, 2}, {3, 6, 8} };

        
        int result = calculation(1,2,3,4, arr);
        int newResult = calculation(5,6,7,8, arr);
        System.out.println("value : " + result);
        System.out.println("value new : " + newResult);

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Saurav",15);
        

      String ageValue = newmethod(map);
      System.out.println("Return ge criteria : "+ ageValue); 

      printNumber(1); 


    }

    static int calculation(int a, int b, int c, int d, String[] arr){
            int x = (a*a) + (b*b) + c*c + d*d;
            return x;
        }

    static String newmethod(HashMap<String,Integer> map){
        if(map.get("Saurav")<=18){
            return "Young";
        }else if(map.get("Saurav")>=18 && map.get("Saurav")<=30){
            return "Adult";
        }else{
            return "old";
        }
        
    }
    //Recurssion : Print number from 1 to 100

    static void printNumber(int x){
        if(x > 100) return;
        System.out.print(x + " ");
        x++;
        printNumber(x);
    }
}

//1)Factorial of a number, 2)find nth term of fabonacie series 3)sum of digits of a number 4)resverse a string