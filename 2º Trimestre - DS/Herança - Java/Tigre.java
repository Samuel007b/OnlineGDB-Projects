public class Tigre extends Mamifero
{
	public Tigre(String nome){
	    super(nome);
	}
	public void soltouCarta(){
	    System.out.printf("%s soltou a carta caraio!\n", getNome());
	}
}