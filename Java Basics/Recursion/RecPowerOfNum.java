public class RecPowerOfNum{

    public static void main(String[] args) {
        int num = 2;
        int power = 4;
        int output =1;
        int outputFinal = powerOfNum(num, power, output);   
        System.out.println("output "+ outputFinal);  

    }

    static int powerOfNum(int num, int power, int output){
        if(power == 0) return output;
        output = output*num;
        return powerOfNum(num, power-1, output);
        
    }

}