public class RotateArray{
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k = 3;
        int temp;

        // for(int j=0; j<3; j++){
        //     for(int i =0; i<arr.length-1; i++){
        //     temp = arr[i];
        //     arr[i] = arr[arr.length-1];
        //     arr[arr.length-1] = temp;
        //     }
        // }

        for(int i = 0; i<arr.length/2; i++){
            temp = arr[i];
            arr[i] = arr[arr.length-1-i];
            arr[arr.length-1-i] = temp;
        }
        for(int i =0; i<k/2; i++){
            temp = arr[i];
            arr[i] = arr[(k-1)-i];
            arr[k-1-i] = temp;
        }
       
        int l = 0;
        for(int i = k; i<(arr.length + k)/2; i++){
            temp = arr[i];
            arr[i] = arr[arr.length-1-l];
            arr[arr.length-1-l] = temp;
            l++;
        }

       
        for(int i =0; i <arr.length; i++){
            System.out.print(" "+ arr[i]);
        }

        System.out.println("");

        



    }

}