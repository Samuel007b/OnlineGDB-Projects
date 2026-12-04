/*
Exercício do Slide 25: TAD para representar números complexos
@author samuelmiranda
*/
public class Complexo{
    private float parteReal, parteImaginaria;
    public Complexo(float parteReal, float parteImaginaria){
        this.parteReal=parteReal;
        this.parteImaginaria=parteImaginaria;
    }
    public float getParteReal(){
        return parteReal;
    }
    public float getParteImaginaria(){
        return parteImaginaria;
    }
}