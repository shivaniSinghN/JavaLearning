



public class BinarySearch{

    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21};
        int numb = 5;


        int op = numberIndex(arr,numb);
        System.err.println("Output index : " + op);
        int i =0;
       int j = arr.length-1;

        int op1 = recNumberIndex(arr,numb,i,j);
        System.err.println("Output index : " + op1);



        
        
        
    }

    static int numberIndex(int[] arr, int numb){
       int i =0;
       int j = arr.length-1;
       while(i<=j){
        int mid = (i+j)/2;
        if(arr[mid]== numb){
            System.out.println("Output : " + mid);
            return mid;
        }else if(arr[mid]> numb){
            j = mid -1;
        }else{
            i = mid +1;
        }
       }
       System.out.println("No muber");
       return -1;
    }

    static  int recNumberIndex(int[] arr, int numb, int i , int j){
        int mid = (i+j)/2;
        if(arr[mid]==numb){
            System.out.println("output : "+ mid);
            return mid;
        }else if(arr[mid]>numb){
            j = mid -1;
            return recNumberIndex(arr, numb, i, j);
        }else{
            i = mid +1;
            return  recNumberIndex(arr, numb, i, j);
        }
    }

}