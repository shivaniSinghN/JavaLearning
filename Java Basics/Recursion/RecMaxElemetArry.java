public class RecMaxElemetArry{
    public static void main(String[] args) {
        int[] arr = {5,8,9,0,5,87};
        int le = arr.length-1;
        int op = maxNumber(arr, le);
        System.err.println("Output : "+op);
        
    }

    static int maxNumber(int[] arr, int le){
        if(le<=0) return 0;
        //int max = Math.max(arr[le], arr[le-1]);
        return Math.max(maxNumber(arr, le), maxNumber(arr, le-1));
    }
}