package BasicProblemTest;

public class CustomeUnCheckedException extends RuntimeException{

    public CustomeUnCheckedException(){
    }
    public CustomeUnCheckedException(String msg){
        super(msg);
    }
    public CustomeUnCheckedException(String msg, Throwable throwable){
        super(msg, throwable);
    }
    public CustomeUnCheckedException(Throwable throwable){
        super(throwable);
    }
}
