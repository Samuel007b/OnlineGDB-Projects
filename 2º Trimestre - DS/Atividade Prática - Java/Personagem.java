/*
TAD para representar personagens
@author athossilvano
@author samuelmiranda
*/
public class Personagem
{
    private String nome;
    private int velocidade;
    private int manobrabilidade;
    private int poder;
    private int pontos=0;
    public Personagem(String nome, int velocidade, int manobrabilidade, int poder){
        this.nome=nome;
        this.velocidade=velocidade;
        this.manobrabilidade=manobrabilidade;
        this.poder=poder;
    }
    public String getNome(){
        return nome;
    }
    public int getVelocidade(){
        return velocidade;
    }
    public int getManobrabilidade(){
        return manobrabilidade;
    }
    public int getPoder(){
        return poder;
    }
    public int getPontos(){
        return pontos;
    }
    public void setNome(String nome){
        this.nome=nome;
    }
    public void setVelocidade(int velocidade){
        this.velocidade=velocidade;
    }
    public void setManobrabilidade(int manobrabilidade){
        this.manobrabilidade=manobrabilidade;
    }
    public void setPoder(int poder){
        this.poder=poder;
    }
    public void setPontos(int pontos){
        this.pontos=pontos;
    }
    public void exibeVencedor(Personagem jog){
        if(jog.getNome()=="Mario")
        {
            System.out.println("\n🏆  MAAAAAAAAAAARIOOOOOOOOOOOOOOOO!!!!!!!!!!!!!!!!!  🏆");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟥 🟥 🟥 🟥 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬛ 🟥 🟥 🟥 ⬜ ⬜ 🟥 🟥 🟥 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟥 🟥 🟥 ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟥 🟥 🟥 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟥 🟥 🟥 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟥 🟥 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟥 🟥 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟥 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟥 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟥 ⬛ ⬛ ⬜ ⬜ 🏻 🏻 ⬜ ⬜ ⬛ ⬛ 🟥 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ 🏻 🏻 ⬜ ⬛ 🏻 🏻 ⬛ ⬜ 🏻 🏻 ⬛ ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🏻 ⬛ 🏻 🏻 ⬜ ⬛ 🏻 🏻 ⬛ ⬜ 🏻 🏻 ⬛ 🏻 ⬛ ⬜");
    		System.out.println("⬜ ⬛ 🏻 ⬛ ⬛ 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 ⬛ ⬛ 🏻 ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ 🏻 ⬛ ⬛ 🏻 🏻 🏻 🏻 ⬛ ⬛ 🏻 ⬛ ⬛ ⬜ ⬜ ");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🏻 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🏻 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬛ 🏻 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🏻 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🏻 🏻 🏻 🏻 🏻 🏻 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ ⬛ 🟥 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟥 ⬛ ⬛ ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟥 🟥 🟥 🟥 🟦 🟦 🟥 🟥 🟦 🟦 🟥 🟥 🟥 🟥 ⬛ ⬜");
    		System.out.println("⬛ 🟥 ⬛ ⬛ 🟥 🟥 🟨 🟨 🟥 🟥 🟨 🟨 🟥 🟥 ⬛ ⬛ 🟥 ⬛");
    		System.out.println("⬜ ⬛ ⬜ ⬜ ⬛ 🟦 🟨 🟨 🟦 🟦 🟨 🟨 🟦 ⬛ ⬜ ⬜ ⬛ ⬜");
    		System.out.println("⬛ ⬜ ⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬛");
    		System.out.println("⬛ ⬜ ⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬛");
    		System.out.println("⬛ ⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 🟦 🟦 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬜ ⬛");
    		System.out.println("⬜ ⬛ ⬛ ⬛ 🟦 🟦 🟦 🟦 🟦 🟦 🟦 🟦 🟦 🟦 ⬛ ⬛ ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 ⬛ ⬛ ⬛ ⬛ 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬛ 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬛ 🟦 🟦 🟦 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟫 🟫 🟫 🟫 ⬛ ⬜ ⬜ ⬛ 🟫 🟫 🟫 🟫 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟫 🟫 🟫 🟫 🟫 ⬛ ⬜ ⬜ ⬛ 🟫 🟫 🟫 🟫 🟫 ⬛ ⬜");
    		System.out.println("⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜");
        }
        else if(jog.getNome()=="Peach")
        {
            System.out.println("\n🏆  PEEEEEEEEEEEEEAAAAAAAAAAACHHHHHH!!!!!!!!!!!!!!!  🏆");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬛ ⬛ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 ⬛ 🟨 🟨 ⬛ 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟧 🟨 🟪 🟪 🟨 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟧 🟧 🟪 🟪 🟧 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ 🟧 ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🟧 🟨 🟧 ⬛ 🟧 🟧 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🟨 🟨 🟨 🟨 🟧 🟨 🟨 🟨 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟧 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟧 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ ⬜ ⬜ ⬜ ⬛ 🟧 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ ⬛ 🟧 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟧 🟨 🟨 🟨 🟨 🟨 🟨 🟧 🟧 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟧 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟨 🟨 🟨 🟨 🟨 🟨 🟨 🟧 🟧 🟧 🟨 🟨 🟨 🟨 🟨 🟧 🟧 🟨 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟧 🟧 🟨 🟨 🟨 🟨 🟨 🟨 🟧 ⬛ ⬛ 🟧 🟨 🟨 🟨 🟧 ⬛ ⬛ 🟨 🟧 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 🟧 🟨 🟨 🟨 🟨 🟨 ⬛ 🟧 🟧 ⬛ 🟧 🟧 🟧 ⬛ 🟧 ⬛ 🟧 🟧 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟧 🟧 🟧 🟧 🟧 🟨 ⬛ 🟧 🏻 🟧 ⬛ ⬛ ⬛ 🟧 ⬛ ⬛ 🟧 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟧 ⬛ ⬛ 🟨 ⬛ 🏻 🏻 ⬛ 🏻 🏻 🏻 ⬛ 🏻 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬛ 🟧 ⬛ 🏻 ⬛ 🟨 ⬛ 🏻 🏻 ⬛ 🏻 🏻 🏻 ⬛ 🏻 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟧 🟨 ⬛🟧 ⬛ 🟨 🟨 ⬛ 🏻 ⬛ 🏻 🏻 🏻 ⬛ 🏻 ⬛ ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬛ ⬛ ⬛ ⬛ 🟨 🟨 🟧 ⬛ 🟦 ⬛ 🟨 ⬛ 🏻 🏻 🏻 🏻 🏻 🏻 🟧 ⬛ 🟧 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟨 🟨 🟨 🟨 ⬛ 🟦 🟦 🟦 ⬛ 🟧 🏻 🏻 ⬛ ⬛ 🏻  🟧 ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟧 🟨 🟨 🟨 🟧 ⬛ 🟦 ⬛ 🟧 ⬛ 🟧 🏻 🏻 🏻 🟧 ⬛ ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ 🟨 🟧 ⬛ ⬛ ⬛ ⬛ ⬛ 🟧 ⬛ ⬛ ⬛ ⬛ ⬛ 🟪 🟪 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟧 🟧 🟧 ⬛ 🟪 🟪 🟪 🟪 🟪 ⬛ 🟪 🟪 🟪 🟨 🟨 ⬛ 🟪 🟪 ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 ⬛ 🟪 🟪 🟪 🟪 🟪 🟪 🟪 ⬛ 🟪 🟨 🟦 🟦 🟨 ⬛ 🟪 🟪 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 ⬛ 🟪 🟪 🟪 🟪 🟪 🟪 🟪 ⬛ 🟪 🟧 🟦 🟦 🟨 ⬛ 🟪 🟪 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 ⬛ 🟪 🟪 🟪 🟪 🟪 🟪 ⬛ 🟪 🟪 🟪 🟧 🟨 🟪 ⬛ 🟪 🟪 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 🟧 ⬛ 🟪 🟪 🟪 🟪 ⬛ ⬛ 🟪 🟪 🟪 🟪 🟪 🟪 ⬛ 🟧 ⬛ ⬜ ⬜ ⬜ ⬜");
        }
        else if(jog.getNome()=="Yoshi")
        {
            System.out.println("\n🏆  YOOOOOOOOOOOSHIIIIIIIIIIIIIII!!!!!!!!!!!!!!!!!!!  🏆");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 ⬛ 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 ⬜ ⬜ ⬜ ⬜ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ 🟩 ⬜ ⬜ ⬛ ⬜ ⬛ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟥 🟧 🟧 ⬛ ⬜ ⬜ ⬜ ⬛ ⬜ ⬛ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 🟥 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ 🟩 🟩 🟩 ⬜ ⬜ ⬜ 🟩 ⬜ ⬛ 🟩 🟩 🟩 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 ⬛ 🟩 🟩 ⬜ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬜ ⬜ 🟩 ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 🟥 ⬛ 🟩 🟩 🟩 ⬜ ⬜ ⬜ 🟩 🟩 🟩 🟩 🟩 ⬛ ⬜ ⬛ 🟩 ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 🟫 ⬛ 🟩 🟩 ⬜ ⬜ ⬜ ⬜ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ 🟩 🟩 ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟩 🟩 🏼 ⬜ ⬜ 🏼 ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟥 ⬛ 🟩 🟩 🏼 🏼 ⬛ ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ 🟩 🟩 🏼 🏼 ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟥 ⬛ 🟩 🟩 🏼 🏼 ⬜ ⬛ 🟩 🟩 🟩 🟩 ⬛ ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ 🟩 🟩 🟩 🏼 🏼 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬛ 🟧 ⬜ ⬛ ⬛ ⬛ 🟩 🟩 ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ 🟧 🟧 ⬛ ⬛ 🟩 🟩 🟩 🟩 ⬜ ⬜ ⬜ ⬛ ⬜ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬛ ⬛ ⬛ ⬜ ⬛ ⬛ 🟩 🟩 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬜ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬛ 🟩 🟩 ⬛ ⬛ 🟩 🟩 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬛ ⬜ 🟩 ⬛ 🟩 🟩 🟩 ⬜ ⬜ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬛ ⬜ ⬜ ⬛ 🟩 🟩 🟩 ⬜ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬛ ⬛ 🟩 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🏼 ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬛ ⬛ 🟩 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🏼 ⬜ ⬛ 🟩 🟩 🟩 🟩 ⬛ ⬜ ⬜ 🏼 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🏼 🏼 🏼 🏼 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟫 🟧 🟧 🟧 ⬛ 🏼 🏼 ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟫 🟧 🟧 🟧 ⬛ ⬛ ⬛ 🟧 ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟫 🟫 🟫 🟧 ⬜ 🟧 ⬛ 🟫 🟧 🟧 🟧 ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟫 🟫 🟧 🟧 🟧 🟧 ⬛ 🟫 🟫 🟧 🟧 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
        }
        else if(jog.getNome()=="Bowser")
        {
            System.out.println("\n🏆  BOOOOOOOOOOWSEEEEEEEEEEEEEEEEEER!!!!!!!!!!!!!!!  🏆");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟩 🟩 🟩 ⬜️ ⬜️ 🟧 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟧 🟧 🟩");
    		System.out.println("➖ 🟧 ➖ ➖ 🟩 ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩");
    		System.out.println("🟧 ⬛️ 🟧 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩");
    		System.out.println("🟧 🟧 🟧 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟧 🟩 🟩 🟩 🟩 🟩");
    		System.out.println("🟧 🟧 🟧 🟧 ⬜️ 🟩 🟩 🟩 🟧 🟧 🟧 🟩 🟩 🟩 🟩");
    		System.out.println("⬜️ 🟧 🟧 🟧 🟩 🟩 🟧 🟧 ⬜️ 🟩 🟧 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 🟩 ⬜️");
    		System.out.println("➖ ⬜️ ➖ 🟧 🟧 🟧 🟧 🟩 🟩 🟩 🟧 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 ⬜️ ⬜️ 🟧 🟩");
    		System.out.println("➖ ⬜️ ➖ ⬜️ ⬜️ 🟩 ⬜️ 🟩 🟩 ⬜️ 🟧 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 ⬜️ ⬜️ ⬜️ 🟧 🟧 🟩 ⬜️ ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ⬜️ ➖ ➖ ➖ 🟩 🟧 🟧 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 ⬜️ 🟧 🟧 🟩 🟩 ⬜️ ⬜️ 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ 🟧 🟧 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟧 🟧 🟩 ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 🟧 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ⬜️ 🟧 🟧 🟧 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 🟧 ➖ ➖ 🟩 🟩 ⬜️ ⬜️ ⬜️ ⬜️ ⬜️ ⬜️ 🟩 🟩 ⬜️ ⬜️ 🟧 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟩 🟩 🟧 🟧 🟧 ⬜️ ⬜️ 🟩 🟩 🟧 🟧 🟩 🟩 🟩 ⬜️ ⬜️ 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 🟧 🟧 ➖ ➖ ⬜️ ⬛️ 🟧 🟧 🟧 ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟧 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 🟧 ⬜️ ⬛️ 🟧 🟧 🟧 ⬛️ ⬜️ 🟧 🟧 🟩 ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 🟧 ⬛️ ⬛️ 🟧 🟧 🟧 🟧 ⬛️ ⬛️ 🟩 🟩 ⬜️ 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟧 ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 ⬜️ ⬛️ 🟧 🟧 🟧 🟧 🟧 🟧 ⬜️ 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 ⬜️ ⬜️ 🟧 🟩 🟩 🟩");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 ⬛️ ⬛️ 🟧 🟧 🟧 🟧 🟧 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 🟩 🟧 🟧 🟩 🟩 ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ ⬛️ 🟧 🟧 🟧 🟧 🟧 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬛️ ⬜️ 🟧 🟧 🟧 ➖ 🟩 🟩 🟩 🟩 🟩 ⬜️ 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 🟧 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟩 🟩 🟩 🟩 🟩 ⬜️ ⬜️ 🟩 🟩 🟩 🟧 🟩 🟩 🟧 🟩");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟩 🟩 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟩 🟩 🟩");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟩 🟩 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️ ⬜️ 🟩 🟩 🟩 🟩");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ 🟧 🟩 🟩 🟩 🟩 🟩 🟩 ⬜️ ⬜️ ⬜️ ⬜️ ⬜️ ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ ⬜️ 🟧 🟧 🟩 🟩 🟧 🟧 🟧 🟧 ⬜️ ⬜️ ⬜️ ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ ⬜️ ⬜️ 🟧 🟧 🟧 🟧 🟧 🟧 🟧 🟧 🟧 🟧 ⬜️ ⬜️");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ ⬜️ 🟧 🟧 ⬜️ ⬜️ 🟧 🟧 🟧 🟧");
    		System.out.println("➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ➖ ⬜️ ⬜️ ⬜️ 🟧 ⬜️ ⬜️ ⬜️ 🟧 🟧 🟧 🟧 🟧");
        }
        else if(jog.getNome()=="Luigi")
        {
            System.out.println("\n🏆  LUUUUUUUUUIIIIIIIIIIIIGIIIIIIIIIIII!!!!!!!!!!!!  🏆");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 ⬛ ⬛ ⬛ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 ⬛ 🏻 🌫 🌫 ⬛ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 ⬛ 🏻 🌫️ 🟩 🌫️ ⬛ 🟩 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 ⬛ 🏻 🌫️ 🟩 🟩 🌫️ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟩 🟩 🟩 ⬛ ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 ⬛ ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 🟩 ⬛ 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 🟩 ⬛ ⬛ ⬛ ⬛ ⬛");
    		System.out.println("⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 ⬛ 🟩 🟩 🟩 🟩 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ 🟩 🟩 🟩 ⬛ 🟩 🟩 ⬛ ⬛ ⬛ 🟧 🟧 🟧 🟧 🟧 🟧 🟧 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟩 🟩 🟩 🟩 ⬛ 🟩 🟩 ⬛ 🟧 🏻 🏻 ⬛ 🏻 🏻 🏻 🏻 ⬛ 🏻 ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬛ 🟩 🟩 🟩 🟩 🟩 ⬛ ⬛ ⬛ 🟧 🏻 🏻 🏻 ⬛ 🏻 🏻 🟧 ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜");
    		System.out.println("⬛ 🟩 🟩 ⬛ ⬛ ⬛ 🟫 🟧 ⬛ 🟧 🏻 🏻 🏻 ⬛ 🏻 🏻 ⬛ 🟧 🏻 🏻 🏻 🏻 ⬛ ⬜");
    		System.out.println("⬜ ⬛ ⬛ 🟧 🏻 🏻 ⬛ 🟧 🟧 ⬛ 🏻 🏻 🏻 🏻 🏻 🏻 🟧 🏻 🏻 🏻 🏻 🏻 🟧 ⬛");
    		System.out.println("⬜ ⬛ 🟧 🏻 ⬛ 🏻 ⬛ 🟫 🟫 ⬛ 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🟧 ⬛");
    		System.out.println("⬜ ⬛ 🟧 🏻 ⬛ 🟧 🏻 ⬛ ⬛ ⬛ 🏻 🟧 ⬛ ⬛ ⬛ ⬛ ⬛ 🟧 🏻 🏻 🏻 🟧 ⬛ ⬜");
    		System.out.println("⬜ ⬛ 🟧 🏻 🟧 ⬛ 🏻 🟧 🏻 🏻 🏻 🟧 ⬛ 🏿 🏿 🏿 🏿 ⬛ 🟧 🟧 🟧 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 🏻 🏻 🏻 🟧 🏻 🏻 🏻 🟧 ⬛ 🏿 🟫 🟫 🟫 🏿 ⬛ ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ 🟧 🏻 🏻 🏻 🟧 🟧 ⬛ 🏿 🟫 🏿 ⬛ 🟧 ⬛ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 ⬛ 🟧 🏻 🏻 🏻 🏻 🟧 ⬛ ⬛ ⬛ 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🟫 ⬛ 🟧 🏻 🏻 🏻 🏻 🟧 🟧 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ 🟧 🟧 🏻 🏻 🏻 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ 🟧 🟧 🟧 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟦 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 ⬛ 🟦 ⬛ 🟩 🟩 ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 ⬛ 🟦 ⬛ 🟩 🟩 ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟩 🟩 🟩 🟩 ⬛ 🟦 🟦 ⬛ 🟩 🟩 ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
        }
        else if(jog.getNome()=="Donkey Kong")
        {
            System.out.println("\n🏆  DOOOOOOONKEEEEEEEEEY KOOOOOOOOOOOONG!!!!!!!!!!!  🏆");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🏿 🟫 🟫 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🏿 🟥 🟥 🟥 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🏿 🏿 🟧 🏿 🏿 🏿 🏻 🏻 🏻 🟧 🟫 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧  🏿 🟧 🟧  🏿 🟥 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬜ 🏿 🟧  🏿 🟧 🏻 🟥 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🏻 🏻 🏻 🏻 🏻 🟧 ⬜ 🟧 🟧 🟥 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬛ 🟧 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🏻 🟧 🟥 🟫 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬛ 🟧 🏻 🏻 🟧 ⬛ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟧 🏻 🏻 🏻 🏻 🟧 🏻 🏻 ⬛ ⬜ ⬜ ⬛ ⬛ 🟧 🟧 🟧 🟧 ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬛ 🟧 🏻 🟧 🏻 🏻 🟧 ⬛ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟧 🏻 🏻 🏻 🟧 🟧 🏻 ⬛ ⬜ ⬛ 🟧 🟧 🏻 🏻 🏻 🏻 🟧 ⬛ ⬜");
    		System.out.println("⬜ ⬛ 🏻 🏻 🏻 🟧 🟧 🏻 🟧 ⬛ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟧 🏻 🏻 🟧 🏻 🟧 ⬛ ⬜ ⬛ 🟧 🏻 🏻 🏻 🏻 🏻 🏻 ⬛ ⬜");
    		System.out.println("⬛ 🟧 🏻 🏻 🏻 🟧 🟧 🏻 🟧 ⬛ ⬜ ⬜ ⬛ ⬛ 🟥 🟥 🟥 🟥 🟥 🟧 🏻 🟧 🟧 ⬛ ⬛ 🏿 ⬛ 🟧 🟧 🏻 🏻 🏻 🏻 🏻 🟧 🟧 ⬛");
    		System.out.println("⬛ 🟧 🟧 🟧 🟧 🟧 🏻 🏻 🟧 ⬛ ⬜ ⬛ ⬛ 🟥 🟥 🟥 🟥 🟥 🟥 🟧 🟧 🟧 🟧 ⬛ 🟫 🟥 ⬛ 🟧 🟧 🟧 🏻 🏻 🏻 🟧 🟧 🟧 ⬛");
    		System.out.println("⬛ 🟧 🏻 🏻 🟧 🟧 🏻 🟧 🟧 ⬛ ⬛ 🟧 ⬛ 🟥 🟥 🟥 🟥 🟥 🟥 🟧 🟧 🟧 ⬛ 🟫 🟥 🟥 ⬛ 🟧 🟧 🟧 🟧 🟧 🟧 🟧 🟧 🟧 ⬛");
    		System.out.println("⬛ 🟧 🟧 🟧 🟧 🟧 🟧 🟧 ⬛ ⬛ ⬛ 🟧 🟧 🟥 🟥 🟥 🟥 🟥 🟧 🟧 🟧 ⬛ 🟧 🟫 🟥 🟫 🟫 ⬛ 🟧 🟧 🟧 🟧 🟧 🟧 🟧 🟧 ⬛");
    		System.out.println("⬛ 🟧 🟧 🟧 🟧 🟧 🟧 ⬛ ⬛ 🟫 🟫 ⬛ 🟧 🏻 🏻 🏻 🟧 🟧 🟧 🟧 ⬛ 🟧 🟧 🟧 🟫 🟫 🟫 🟫 ⬛ ⬛ 🟧 🟧 🟧 🟧 🟧 🟧 ⬛");
    		System.out.println("⬜ ⬛ 🟧 🟧 🟧 🟧 ⬛ ⬛ 🟫 🟫 🟫 🟫 ⬛ 🟧 🟧 🟧 🟧 🟧 ⬛ ⬛ 🟧 🟧 🏻 🟧 🟫 🟫 🟫 🟫 🟫 ⬛ ⬛ 🟧 🟧 🟧 🟧 ⬛ ⬜");
    		System.out.println("⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ 🟫 🟫 🟫 🟫 🟫 🟧 ⬛ ⬛ ⬛ ⬛ ⬛ 🟫 🟧 🟧 🏻 🏻 🟧 🟫 🟫 🟫 🟫 🟫 🟫 🏿 ⬛ ⬛ ⬛ ⬛ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ 🏿 🏿 🏿 🏿 🏿 🟫 🟫 ⬛ 🟧 🟧 🟧 🟫 🟫 🟫 🟧 🟧 🏻 🏻 🏻 🟧 🟫 🟫 🟫 🟫 🏿 🏿 🏿 🏿 ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🏿 🏿 ⬛ 🟧 🟧 🟧 🟫 🟥 🟫 🟧 🟧 🏻 🏻 🟧 🟧 🟫 🏿 🏿 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🟫 🟥 🟥 🟥 🟫 🟧 🟧 🟧 🟧 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 🟥 🟥 🟥 🟫 🟧 🟧 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 🟥 🟥 🟥 🟫 🟧 🟫 🏿 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟫 🟧 🟧 🟨 🟫 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟥 🟫 🟨 🟧 🟥 🟫 🟥 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟥 🟫 🟫 🟧 🟨 🟧 🟫 🟥 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟥 🟥 🟥 🟫 🟥 🟥 🟥 🟫 🟥 🟥 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟥 🟥 🟫 🟫 🟫 🟫 🟥 🟫 🟥 🟥 🟥 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟥 🟫 🟫 🟫 🏿 🏿 🟫 🟫 🟫 🟥 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟫 🟫 🏿 🏿 ⬜ ⬜ ⬜ 🟫 🏿 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🏿 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ 🏿 🟫 🟫 🟫 🏿 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🟧 🟧 🟧 ⬛ ⬜ ⬜ ⬜ ⬛ 🟧 🟧 🟧 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟧 🏿 🏿 🟧 🏿 ⬛ ⬜ ⬜ ⬜ ⬛ 🟧 🏿 🏿 🟧 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
    		System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
        }
        else if(jog.getNome()=="Toad")
        {
            System.out.println("\n🏆  TOOOOOOOOOOAAAAAAAAAAAAADDDDDDDD!!!!!!!!!!!!!!!!!  🏆");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬜ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟥 ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟥 🟥 ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟥 🟥 ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 🟥 🟥 ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟥 ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 🟥 🟥 🟥 🟥 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 🟥 🟥 🟥 🟥 ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 🟥 🟥 🟥 🟥 ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 🟥 🟥 ⬜ ⬜ 🟥 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 ⬜ ⬜ ⬜ 🟥 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟨 🟨 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 🟨 ⬛ 🟨 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 🟨 ⬛ 🟨 🟨 🟨 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 🟨 🟨 🟨 🟨 🟨 🟨 ⬛ ⬜ ⬜ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ 🟨 🟨 🟨 🟨 🟨 ⬛ ⬜ ⬜ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 🟨 🟨 🟨 🟨 ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 ⬛ ⬛ ⬛ 🟨 ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ 🟨 🟨 🟨 🟨 🟨 ⬛ 🟦 ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 🟨 🟨 🟨 🟨 🟨 🟨 ⬛ 🟦 🟦 ⬛ ⬜ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ 🟨 🟨 🟨 🟨 🟨 🟨 ⬛ 🟦 🟦 🟦 ⬛ ⬛ 🟥 🟥 ⬛ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ 🟨 🟨 ⬛ ⬛ 🟦 🟦 🟦 🟦 🟦 ⬛ 🟥 🟥 ⬛ ⬜ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬜ ⬛🏽🏽🏽 ⬛ 🟥 🟥 🟥 🟥 ⬛ ⬛ ⬛ 🟦 🟦 🟦 🟦 🟦 🟦 ⬛ 🟥 🟥 🟥 ⬛ ⬜ ⬜ ⬜");
            System.out.println("⬜ ⬛🏽 ⬛ ⬛ ⬛ ⬛ 🟥 🟥 🟥 🟥 ⬜ ⬜ ⬜ ⬛ 🟦 🟦 🟦 🟦 🟦 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜");
            System.out.println("⬜ ⬛ ⬛🏽🏽 ⬛ ⬛ ⬛ 🟥 🟥 🟥 🟥🏽🏽 ⬛ 🟦 🟦 🟦 🟦 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜");
            System.out.println("⬜ ⬛🏽 ⬛ ⬛🏽 ⬛ ⬛ 🟥 🟥 🟥 🟥🏽🏽🏽 ⬛ ⬛ ⬛ ⬛🏽 ⬛ ⬛ ⬛🏽🏽 ⬛ ⬛ ⬜");
            System.out.println("⬛ ⬛ ⬛🏽🏽 ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛🏽🏽🏽🏽 ⬜ ⬛ ⬛🏽 ⬛ ⬛🏽 ⬛ ⬛");
            System.out.println("⬛ ⬛🏽 ⬛ ⬛🏽 ⬛ ⬛🏽🏽🏽🏽🏽🏽🏽🏽🏽 ⬜ ⬜ 🟥 ⬛ ⬛🏽 ⬛ ⬜🏽 ⬛ ⬛");
            System.out.println("⬛ ⬛🏽 ⬛ ⬜🏽 ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ 🟥 🟥 🟥 ⬛ ⬛🏽 ⬜ ⬜🏽 ⬛ ⬛");
            System.out.println("⬜ ⬛ ⬛🏽🏽 ⬛ ⬛ ⬜ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬛ ⬜ ⬛ ⬛🏽🏽 ⬛ ⬛ ⬜");
            System.out.println("⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬜ ⬛ ⬛ ⬛ ⬛ ⬜ ⬜");
        }
    }
}