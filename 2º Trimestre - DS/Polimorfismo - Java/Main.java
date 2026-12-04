/*
Programa principal para demonstrar conceitos de polimorfismo
@author samuelmiranda
*/
public class Main
{
	public static void main(String[] args) {
		Video v1 = new Video("Carros");
		v1.play();
		Filme f1 = new Filme("Velozes & Furiosos");
		f1.play();
		f1.play("português");
		f1.play("inglês", "árabe");
		Serie s1 = new Serie("Chiquititas", 3, 7);
		s1.play(2, 5); // Episódio Válido
		s1.play(3,8); // Episódio Inválido
	}
}
