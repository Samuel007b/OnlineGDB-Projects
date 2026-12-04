/*
TAD para representar subclasse de cobras
@author samuelmiranda
*/
public class Cobra extends Reptil implements Fuma{
    public Cobra(String nome){
        super(nome);
    }
    public void emitirSom(){
        System.out.println("O animal "+getNome()+" faz o som Shhhhhhhhhh!!");
    }
}