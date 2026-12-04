/*
Programa principal para teste de classe abstrata
@author samuelmiranda
*/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int op;
		float posx, posy, altura;
		String nome;
		do
		{
		    exibirMenu();
    		op = sc.nextInt();
    		sc.nextLine(); // Limpa buffer
    		switch(op)
    		{
    		    case 1:
    		    {
    		        System.out.println("Qual o nome do animal?");
        		    nome = sc.nextLine();
        		    System.out.println("Qual sua posição horizontal?");
        		    posx = sc.nextFloat();
        		    System.out.println("Qual sua posição vertical?");
        		    posy = sc.nextFloat();
        		    Cachorro c = new Cachorro(nome, posx, posy);
    		        c.emitirSom();
    		        consegueAndar(c);
        		    consegueVoar(c);
        		    consegueFumar(c);
    		        c.avancar(10, 20);
    		        c.recuar(15, 10);
    		        break;
    		    }
    		    case 2:
    		    {
    		        System.out.println("Qual o nome do animal?");
        		    nome = sc.nextLine();
        		    System.out.println("Qual sua posição horizontal?");
        		    posx = sc.nextFloat();
        		    System.out.println("Qual sua posição vertical?");
        		    posy = sc.nextFloat();
        		    Gato g = new Gato(nome, posx, posy);
    		        g.emitirSom();
    		        consegueAndar(g);
        		    consegueVoar(g);
        		    consegueFumar(g);
    		        g.avancar(10, 20);
    		        g.recuar(15, 10);
    		        break;
    		    }
    		    case 3:
    		    {
    		        System.out.println("Qual o nome do animal?");
        		    nome = sc.nextLine();
        		    System.out.println("Qual sua posição horizontal?");
        		    posx = sc.nextFloat();
        		    System.out.println("Qual sua posição vertical?");
        		    posy = sc.nextFloat();
        		    System.out.println("Qual sua altura?");
        		    altura = sc.nextFloat();
        		    Pardal p = new Pardal(nome, posx, posy, altura);
        		    p.emitirSom();
        		    consegueAndar(p);
        		    consegueVoar(p);
        		    consegueFumar(p);
        		    p.avancar(10, 20);
    		        p.recuar(15, 10);
    		        p.subir(5);
    		        p.descer(10);
    		        break;
    		    }
    		    case 4:
    		    {
    		        System.out.println("Qual o nome do animal?");
        		    nome = sc.nextLine();
        		    System.out.println("Qual sua posição horizontal?");
        		    posx = sc.nextFloat();
        		    System.out.println("Qual sua posição vertical?");
        		    posy = sc.nextFloat();
        		    Rato r = new Rato(nome, posx, posy);
        		    r.emitirSom();
        		    consegueAndar(r);
        		    consegueVoar(r);
        		    consegueFumar(r);
        		    r.avancar(10, 20);
    		        r.recuar(15, 10);
    		        break;
    		    }
    		    case 5:
    		    {
    		        System.out.println("Qual o nome do animal?");
        		    nome = sc.nextLine();
        		    Cobra s = new Cobra(nome);
        		    s.emitirSom();
        		    consegueAndar(s);
        		    consegueVoar(s);
        		    consegueFumar(s);
        		    break;
    		    }
    		    case 6:
    		    {
    		        System.out.println("Programa finalizado!");
    		        break;
    		    }
    		    default:
    		    {
    		        break;
    		    }
    		}
		}while(op!=6);
		sc.close();
	}
	private static void exibirMenu(){
        System.out.println("\nQual o seu animal de estimação?\nDigite [1] para cachorro;\nDigite [2] para gato;\nDigite [3] para pardal;\nDigite [4] para rato;\nDigite [5] para cobra;\nDigite [6] para sair.");
    }
    /*
    private static void anda(Anda animal){
        Animal a = (Animal) animal;
        System.out.println("O animal "+a.getNome()+" é capaz de andar.");
    }
    private static void voa(Voa animal){
        Animal a = (Animal) animal;
        System.out.println("O animal "+a.getNome()+" é capaz de voar.");
    }
    */
    private static void consegueAndar(Animal animal){
        if(animal instanceof Anda)
            System.out.println("O animal "+animal.getNome()+" é capaz de andar.");
        else
            System.out.println("O animal "+animal.getNome()+" não é capaz de andar.");
    }
    private static void consegueVoar(Animal animal){
        if(animal instanceof Voa)
            System.out.println("O animal "+animal.getNome()+" é capaz de voar.");
        else
            System.out.println("O animal "+animal.getNome()+" não é capaz de voar.");
    }
    private static void consegueFumar(Animal animal){
        if(animal instanceof Fuma)
            System.out.println("O animal "+animal.getNome()+" vai fumar.");
        else
            System.out.println("O animal "+animal.getNome()+" não é capaz de fumar.");
    }
}