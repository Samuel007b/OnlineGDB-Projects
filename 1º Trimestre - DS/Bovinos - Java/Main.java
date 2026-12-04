/*
Programa principal da TAD sobre Bovinos
@author samuelmiranda
*/

public class Main
{
	public static void main(String[] args) {
		Bovinos boi1 = new Bovinos("Ferdinando", "Taurino", 1000f);
		System.out.println("Nome = "+boi1.getNome());
		System.out.println("Raça = "+boi1.getRaca());
		System.out.println("Peso = "+boi1.getPeso()+"kg");
		
		Bovinos boi2 = new Bovinos();
		boi2.setNome("Teló");
		boi2.setRaca("Nelore");
		boi2.setPeso(2000);
		System.out.println("");
		System.out.println("Nome = "+boi2.getNome());
		System.out.println("Raça = "+boi2.getRaca());
		System.out.println("Peso = "+boi2.getPeso()+"kg");
		
	}
}
