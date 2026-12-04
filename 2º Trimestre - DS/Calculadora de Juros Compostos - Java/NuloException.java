/*
TAD para representar exceção de valor igual a zero
@author samuelmiranda
*/
public class NuloException extends Exception{
    public NuloException(){
        super();
    }
    public NuloException(String msg) {
        super(msg);
    }
}