public  class RecSumOfElementArr{
    public static void main(String[] args) {
        int[] arr = {1,2,3,9,10,15,30};
        int len = arr.length-1;
        int output = 0;
        int op = arrayGiven(arr,len);
        System.out.println("Output sum : " + op);
    }

    public static int arrayGiven(int[] arr, int len){
        if(len<0) return 0;
        return arr[len] + arrayGiven(arr, len-1);
    }
}