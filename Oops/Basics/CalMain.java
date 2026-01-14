public class CalMain{
    public static void main(String[] args) {
        Calculator input = new Calculator(9,4);
        System.out.println("value of sum: "+ input.sum());
        System.out.println("value of difference: "+ input.difference());
        System.out.println("value of multiplication: "+ input.multiple());
        System.out.println("value of divistion : "+ input.divisible());

        System.out.println("value of sum: "+ input.sum(8,9,10));
        System.out.println("value of difference: "+ input.difference(input.x, input.y));
        System.out.println("value of multiplication: "+ input.multiple(5,6));
        System.out.println("value of divistion : "+ input.divisible(12,3));
    }
}