public class Main
{
	public static void main(String[] args) {
		Cachorro c1 = new Cachorro("Amora");
		c1.comer();
		c1.beber();
		c1.latir();
		c1.lamber();
		Gato g1 = new Gato("Felix");
		g1.comer();
		g1.beber();
		g1.miar();
		g1.amamentar();
		Dragao d1 = new Dragao("Foguinho");
		d1.comer();
		d1.beber();
		d1.voar();
		d1.soltarFogo();
		Pombo p1 = new Pombo("Rolinha");
		p1.comer();
		p1.beber();
		p1.voar();
		p1.enviarCarta();
		//System.out.printf("%s já enviou %d cartas!", p1.getNome(), p1.getCartasEnviadas());
		
		Tigre t1 = new Tigre("Tigrinho");
		t1.soltouCarta();
		
	}
}
