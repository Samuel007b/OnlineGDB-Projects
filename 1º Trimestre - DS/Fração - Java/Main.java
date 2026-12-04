/*
Programa sobre Frações
@author samuelmiranda
*/

import java.util.Scanner;
public class Main
{
    public static final float MAX_NUMERADOR=1000;
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Minhas Frações");
        Fracao f1 = new Fracao();
        f1.denominador=0;
        System.out.println("");
        System.out.println("Digite o numerador:");
        f1.numerador = sc.nextFloat();
        do
        {
            System.out.println("Digite o denominador:");
            f1.denominador = sc.nextFloat();
        }while(f1.denominador==0);
        f1.mostrarFracao();
        System.out.println("Resultado = " + f1.mostrarResultado());
        sc.close();
    }
}