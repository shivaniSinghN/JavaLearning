public class Calculator{
    double x;
    double y;
    double z;

    public Calculator(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Calculator(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double sum(){
        double sum = x+y;
        return sum;
    }

    public double difference(){
        double diff = x-y;
        return diff;
    }

    public double multiple(){
        double multi = x*y;
        return multi;
    }

    public double divisible(){
        double dic = x/y;
        return dic;
    }

    public double sum(double  x, double  y, double z){
        double sum = x+y+z;
        return sum;
    }

    public double difference(double x, double y){
        double diff = x-y;
        return diff;
    }

    public double multiple(double x, double y){
        double multi = x*y;
        return multi;
    }

    public double divisible(double x, double y){
        double dic = x/y;
        return dic;
    }

    

    
}