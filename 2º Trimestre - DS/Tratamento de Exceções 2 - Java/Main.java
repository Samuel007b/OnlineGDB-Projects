/*
Programa principal para tratamento de exceções
@author samuelmiranda
*/
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main
{
	public static void main(String[] args) {
    	try(Scanner sc = new Scanner(System.in)){
    	    teste02(sc);
    	}
    	catch(ArrayIndexOutOfBoundsException aiobe){
    	    System.out.println("Posição inválida do vetor!");
    	    System.out.println("Mensagem original: "+aiobe.getMessage());
    	}
    	catch(InputMismatchException ime){
    	    System.out.println("Entrada Inválida!");
    	}
    	catch(RuntimeException re){
    	    System.out.println("Ocorreu um erro inesperado, tente novamente mais tarde!");
    	}
	}
	private static void teste02(Scanner sc){
	    String nomes[] = new String[2];
	    nomes[0]="Pedro";
	    nomes[1]="Maria";
	    System.out.println("\nInforme o índice desejado:");
	    int indice = sc.nextInt();
	    System.out.println(nomes[indice]);
	}
	/*
	public static void teste03() throws IOException{
	    String filePath = "docX.txt";
	    
	}
	*/
}
