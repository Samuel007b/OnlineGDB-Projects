public class Gato extends Mamifero
{
	public Gato(String nome){
	    super(nome);
	}
	public void miar(){
	    System.out.printf("%s miou\n", getNome());
	}
}