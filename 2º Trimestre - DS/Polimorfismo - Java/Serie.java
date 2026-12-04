public class Serie extends Filme{
    private int temporadas;
    private int episodiosPorTemporada;
    private int episodioAtual;
    private int temporadaAtual;
    public Serie(String nome, int temporadas, int episodiosPorTemporada){
        super(nome);
        setAudio("português");
        setLegenda("nenhuma");
        this.temporadas=temporadas;
        this.episodiosPorTemporada=episodiosPorTemporada;
        this.episodioAtual = 1;
        this.temporadaAtual= 1;
    }
    public String toString(){
        String informacao = String.format("Série %s %02dx%02d (audio %s, legenda %s)", getNome(), temporadaAtual, episodioAtual, getAudio(), getLegenda());
        return informacao;
    }
    public void play(int temporadaAtual, int episodioAtual){
        if(validarEpisodio(temporadaAtual, episodioAtual)){ // não é necessário (... == true)
            this.temporadaAtual = temporadaAtual;
            this.episodioAtual = episodioAtual;
            System.out.println("Play: "+toString());
        }
        else
            System.out.println("Episódio Inválido!");
    }
    private boolean validarEpisodio(int temporadaAtual, int episodioAtual){
        if(temporadaAtual==0 || episodioAtual==0)
            return false;
        else if(temporadaAtual>temporadas || episodioAtual>episodiosPorTemporada)
            return false;
        else
            return true;
    }
    public int getTemporadas(){
        return temporadas;
    }
    public void setTemporadas(int temporadas){
        this.temporadas=temporadas;
    }
    public int getEpisodiosPorTemporada(){
        return episodiosPorTemporada;
    }
    public void setEpisodiosPorTemporada(int episodiosPorTemporada){
        this.episodiosPorTemporada=episodiosPorTemporada;
    }
    public int getTemporadaAtual(){
        return temporadaAtual;
    }
    public void setTemporadaAtual(int temporadaAtual){
        this.temporadaAtual=temporadaAtual;
    }
    public int getEpisodioAtual(){
        return episodioAtual;
    }
    public void setEpisodioAtual(int episodioAtual){
        this.episodioAtual=episodioAtual;
    }
}