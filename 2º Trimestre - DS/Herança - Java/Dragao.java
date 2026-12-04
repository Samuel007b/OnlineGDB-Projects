public class Dragao extends Aves
{
	public Dragao(String nome){
	    super(nome);
	}
	public void soltarFogo(){
	    System.out.printf("%s soltou uma bola de fogo\n", getNome());
	}
}