

public class Main{
    public static void main(String[] args)
    {
        SimpleCalculator a = new SimpleCalculator(); 

        a.setFirstNumber(10);
        a.setSecondNumber(5);

        System.out.println("Addition of " +a.getFirstNumber() + " and " + a.getSecondNumber() + " is " + a.getAdditionResult() );
        System.out.println("Division  of " +a.getFirstNumber() + " and " + a.getSecondNumber() + " is " + a.getDivisionResult() );



    }
}