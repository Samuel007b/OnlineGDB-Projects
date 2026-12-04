/*
Programa principal para teste de classe abstrata
@author samuelmiranda
*/
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
    	Scanner sc = new Scanner(System.in);
    	int a, b;
    	float divisao=0;
        while (true)
        {
            try
            {
                System.out.println("Informe um número inteiro");
                a = sc.nextInt();
                System.out.println("Informe outro número inteiro");
                b = sc.nextInt();
                divisao = a / b;
                System.out.println("Resultado a/b = " + divisao);
                break;
            }
            catch (InputMismatchException ime)
            {
                System.out.println("ERRO! Número inválido");
                sc.next();
            }
            catch (ArithmeticException ae)
            {
                System.out.println("ERRO! Divisão por zero!");
            }
        }
        sc.close();
    }
}