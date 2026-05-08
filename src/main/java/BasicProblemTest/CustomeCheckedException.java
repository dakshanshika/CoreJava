package BasicProblemTest;

public class CustomeCheckedException extends Exception{

    public CustomeCheckedException(){
    }
    public CustomeCheckedException(String msg){
        super(msg);
    }
    public CustomeCheckedException(String msg, Throwable throwable){
        super(msg, throwable);
    }
    public CustomeCheckedException(Throwable throwable){
        super(throwable);
    }
}
