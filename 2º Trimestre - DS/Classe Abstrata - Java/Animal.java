/*
TAD para representar a superclasse abstrata de um animal qualquer
@author samuelmiranda
*/
abstract public class Animal{
    private String nome;
    public Animal(String nome){
        this.nome=nome;
    }
    public String getNome(){
        return nome;
    }
    abstract public void emitirSom();
    
}