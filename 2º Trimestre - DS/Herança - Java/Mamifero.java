public class Mamifero extends Animal
{
	public Mamifero(String nome){
	    super(nome);
	}
	public void amamentar(){
	    System.out.printf("%s amamentou seus filhotes\n", getNome());
	}
}