package BasicProblemTest;

public class basicProblemMain {

    public static void main(String[] args) throws ArithmeticException, NullPointerException{
        int result = 5/0;

    }

    public static void testForException(){
        try{
            int result = 5/0;
        }catch(ArithmeticException e){
            System.out.println("Airtmetic exception is thrown");
        }
    }
}
