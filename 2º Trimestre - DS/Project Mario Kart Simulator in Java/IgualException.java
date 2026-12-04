/*
TAD para representar exceção de repetição de um mesmo personagem
@author athossilvano
@author samuelmiranda
*/
public class IgualException extends Exception{
    public IgualException(){
        super();
    }
    public IgualException(String msg) {
        super(msg);
    }
}