/*
TAD para representar exceção de opção inválida de personagem
@author athossilvano
@author samuelmiranda
*/
public class NumException extends Exception{
    public NumException(){
        super();
    }
    public NumException(String msg) {
        super(msg);
    }
}