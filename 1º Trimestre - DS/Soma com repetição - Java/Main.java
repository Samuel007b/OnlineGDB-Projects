/*
Exercício do Slide 23 - Soma de Números Inteiros
@author samuelmiranda
*/
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int i, a=0, quant_numeros;
        System.out.println("Digite quantos números você deseja somar: ");
        quant_numeros = sc.nextInt();
        for(i=1; i<=quant_numeros; i++)
        {
            System.out.println("Digite o valor do próximo número: ");
            a += sc.nextInt();
        }
        System.out.println("Valor da soma é igual a " + a);
        sc.close();
    }
}