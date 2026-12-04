/*
TAD para representar subclasse de pardais
@author samuelmiranda
*/
public class Pardal extends Ave implements Anda, Voa{
    private float posx, posy, altura;
    public Pardal(String nome, float posx, float posy, float altura){
        super(nome);
        this.posx = posx;
        this.posy = posy;
        this.altura=altura;
    }
    public void avancar(float deslx, float desly) {
        posx += deslx;
        posy += desly;
        System.out.println("O animal "+getNome()+" avançou para as coordenadas x = "+posx+" e y = "+posy);
    }
    public void recuar(float deslx, float desly) {
        posx -= deslx;
        posy -= desly;
        System.out.println("O animal "+getNome()+" recuou para as coordenadas x = "+posx+" e y = "+posy);
    }
    public void subir(float desl_alt) {
        altura += desl_alt;
        System.out.println("O animal "+getNome()+" subiu para a altura "+altura);
    }
    public void descer(float desl_alt) {
        altura -= desl_alt;
        System.out.println("O animal "+getNome()+" desceu para a altura "+altura);
    }
    public void emitirSom(){
        System.out.println("O animal "+getNome()+" faz o som PruPruPru!!");
    }
}