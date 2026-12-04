public class Aves extends Animal
{
	public Aves(String nome){
	    super(nome);
	}
	public void voar(){
	    System.out.printf("%s voou\n", getNome());
	}
}