/*
Exercício do Slide 26/29 - Situação Eleitoral
@author samuelmiranda
*/
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner voto = new Scanner(System.in);
        int op, idade=0;
        do
        {
            while(idade<=0)
            {
                System.out.println("Quantos anos você tem: ");
                idade = voto.nextInt();
            }
            if (idade<16)
                System.out.println("Não pode votar");
            else if(idade<18 || idade>=70)
                System.out.println("Voto facultativo");
            else
                System.out.println("Voto obrigatório");
            System.out.println("Digite [1] para sair ou outra tecla para continuar... ");
            op = voto.nextInt();
        }while(op!=1);
        voto.close();
    }
}