/*
TAD para representar exceções - Slides 25 e 26
@author samuelmiranda
*/
public class MyException extends RuntimeException{
    public MyException(){
        super();
    }
    public MyException(String msg){
        super(msg);
    }
}