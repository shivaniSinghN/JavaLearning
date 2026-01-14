public class RecPrintNumberToN{
    
    public static void main(String[] args){
        int num = 5;
        printNto1(num);
        System.out.println(" ");
        int count = 0;
        print1ToN(num, count);

    }

    public static void printNto1(int num){
        System.out.print(num+ " ");
        if(num == 0) return;
        printNto1(num-1);
        
    }

    public static void print1ToN(int num, int count){
        if(count == num+1) return;
        System.out.print(count+" ");
        count++;
        print1ToN(num, count);
    }
    
}

// 1. write meaningful variable and function name
//2. recussion syntax : base condition -> Operation of recurssion method -> call recurssion