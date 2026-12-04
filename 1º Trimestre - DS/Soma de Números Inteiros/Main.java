/*
Exercício do Slide 23 - Soma de Números Inteiros
@author samuelmiranda
*/
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner soma = new Scanner(System.in);
        int a=0;
        System.out.println("Digite o valor de a: ");
        a = soma.nextInt();
        System.out.println("Digite o valor de b: ");
        a += soma.nextInt();
        System.out.println("Valor de a+b é igual a " + a);
        soma.close();
    }
}