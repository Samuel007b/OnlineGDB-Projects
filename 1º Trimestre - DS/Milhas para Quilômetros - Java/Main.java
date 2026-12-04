/*
Programa principal para converter Milhas em Quilômetros e vice-versa
@author samuelmiranda
*/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Util obj = new Util();
		int op1, op2;
		double valorMilhas, valorKm;
		System.out.println("----- Conversor Milhas <--> Quilômetros -----");
    	do{
    		System.out.println("");
    		do{
        		System.out.println("Digite [1] para converter milhas para quilômetros ou digite [2] para converter quilômetros para milhas:");
        		op1 = sc.nextInt();
    		}while(op1!=1 && op1!=2);
    		if(op1==1){
        		System.out.println("Digite o valor em milhas: ");
        		valorMilhas = sc.nextDouble();
        		System.out.println("Este valor é igual a "+obj.converteMilhasEmKm(valorMilhas)+" km.");
    		}
    		else{
        		System.out.println("Digite o valor em quilômetros: ");
        		valorKm = sc.nextDouble();
        		System.out.println("Este valor é igual a "+obj.converteKmEmMilhas(valorKm)+" milhas.");
    		}
    		System.out.println("");
    		System.out.println("Digite [1] para sair ou outro número para continuar... ");
    		op2 = sc.nextInt();
    	}while(op2!=1);
		sc.close();
	}
}