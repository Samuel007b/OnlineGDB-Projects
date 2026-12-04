/*
TAD para representar vídeos
@author samuelmiranda
*/
public class Video {
    private String nome;
    public Video(String nome){
        this.nome=nome;
    }
    public void play(){
        System.out.printf("Play: %s\n", nome);
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome=nome;
    }
}