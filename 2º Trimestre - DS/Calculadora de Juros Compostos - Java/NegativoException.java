/*
TAD para representar exceção de valor negativo
@author samuelmiranda
*/
public class NegativoException extends Exception{
    public NegativoException(){
        super();
    }
    public NegativoException(String msg) {
        super(msg);
    }
}