public class Pombo extends Aves
{
	int cartasEnviadas;
	public Pombo(String nome){
	    super(nome);
	    cartasEnviadas=10;
	}
	public void enviarCarta(){
	    System.out.printf("%s enviou uma carta\n", getNome());
	    cartasEnviadas++;
	}
	public int getCartasEnviadas(){
	    return cartasEnviadas;
	}
}