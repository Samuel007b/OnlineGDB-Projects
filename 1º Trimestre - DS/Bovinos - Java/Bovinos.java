/*
TAD para representar bovinos
@author samuelmiranda
*/

public class Bovinos{
    private String nome;
    private String raca;
    private float peso;
    
    public Bovinos(){
        this.nome = "";
        this.raca = "Labrador";
        this.peso=500;
    }
    
    public Bovinos(String nome, String raca, float peso){
        this.nome = nome;
        this.raca = raca;
        this.peso=peso;
    }
    
    public String getNome(){
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getRaca(){
        return raca;
    }
    public void setRaca(String raca) {
        this.raca = raca;
    }
    public float getPeso(){
        return peso;
    }
    public void setPeso(float peso){
        this.peso=peso;
    }
}