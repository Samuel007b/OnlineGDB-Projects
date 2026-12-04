/*
Exercício do Slide 26: Programa principal para soma de números complexos
@author samuelmiranda
*/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a parte real do primeiro número complexo:");
        float pr1 = sc.nextFloat();
        System.out.println("Digite a parte imaginária do primeiro número complexo:");
        float pi1 = sc.nextFloat();
        Complexo c1 = new Complexo(pr1, pi1);
        System.out.println("Digite a parte real do segundo número complexo:");
        float pr2 = sc.nextFloat();
        System.out.println("Digite a parte imaginária do segundo número complexo:");
        float pi2 = sc.nextFloat();
        Complexo c2 = new Complexo(pr2, pi2);
        Complexo cr = soma(c1, c2);
        System.out.println("A soma destes números complexos possui parte real igual a "+(cr.getParteReal())+" e parte imaginária igual a "+(cr.getParteImaginaria())+".");
        sc.close();
	}
	public static Complexo soma(Complexo c1, Complexo c2){
	    Complexo zr = new Complexo(c1.getParteReal()+c2.getParteReal(), c1.getParteImaginaria()+c2.getParteImaginaria());
	    return zr;
	}
}
