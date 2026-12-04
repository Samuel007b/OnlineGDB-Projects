/*
TAD para representar subclasse de gatos
@author samuelmiranda
*/
public class Gato extends Mamifero implements Anda{
    private float posx, posy;
    public Gato(String nome, float posx, float posy){
        super(nome);
        this.posx = posx;
        this.posy = posy;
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
    public void emitirSom(){
        System.out.println("O animal "+getNome()+" faz o som MiauMiau!!\n");
    }
}