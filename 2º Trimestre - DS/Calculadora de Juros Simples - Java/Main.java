/*
Programa principal para execução de Calculadora de Juros Simples
@author samuelmiranda
*/
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main(String[] args) {
        System.out.println("----- Calculadora de Juros Simples -----\n");
        int erro, periodo=-1;
        double valorInicial=-1, taxaJuros=-1, montante, juros;
        try(Scanner sc = new Scanner(System.in))
        {
            do
            {
                erro=0;
                try
                {
                    if(valorInicial==-1)
                    {
                        valorInicial = insereValorInicial(sc);
                        sc.nextLine();
                    }
                    if(taxaJuros==-1)
                    {
                        taxaJuros = insereTaxaJuros(sc);
                        sc.nextLine();
                    }
                    if(periodo==-1)
                        periodo = inserePeriodo(sc);
                }
                catch(InputMismatchException ime)
                {
                    System.out.println("Número Inválido! Digite novamente.");
                    erro=1;
                }
                catch(NegativoException ne)
                {
                    System.out.println("Este valor não pode ser negativo! Digite novamente.");
                    erro=1;
                }
                sc.nextLine();
            }while(erro==1);
        }
        montante = calculaMontante(valorInicial, taxaJuros, periodo);
        juros = montante-valorInicial;
        exibeMontante(montante, valorInicial, juros);
    }
    private static double insereValorInicial(Scanner sc) throws NegativoException
    {
        double a;
        System.out.println("Qual o valor inicial (R$)?");
        a = sc.nextDouble();
        if(a<0)
            throw new NegativoException();
        return a;
    }
    private static double insereTaxaJuros(Scanner sc) throws NegativoException
    {
        String entrada;
        char op;
        double a;
        do
        {
            System.out.println("A taxa de juros é mensal [M] ou anual [A]?");
            entrada = sc.nextLine();
            op = entrada.charAt(0);
            if((op!='M')&&(op!='m')&&(op!='A')&&(op!='a'))
                System.out.println("Opção Inválida! Digite novamente.");
        }while((op!='M')&&(op!='m')&&(op!='A')&&(op!='a'));
        if((op=='M')||(op=='m'))
        {
            System.out.println("Qual a taxa de juros mensal (%)?");
            a = sc.nextDouble();
            if(a<0)
                throw new NegativoException();
            else
                return a/100;
        }
        else
        {
            System.out.println("Qual a taxa de juros anual (%)?");
            a = sc.nextFloat();
            if(a<0)
                throw new NegativoException();
            else
                return a/1200;
        }
    }
    private static int inserePeriodo(Scanner sc) throws NegativoException
    {
        String entrada;
        char op;
        int a;
        do
        {
            System.out.println("O período é em meses [M] ou em anos [A]?");
            entrada = sc.nextLine();
            op = entrada.charAt(0);
            if((op!='M')&&(op!='m')&&(op!='A')&&(op!='a'))
                System.out.println("Opção Inválida! Digite novamente.");
        }while((op!='M')&&(op!='m')&&(op!='A')&&(op!='a'));
        if((op=='M')||(op=='m'))
        {
            System.out.println("Qual o período em meses?");
            a = sc.nextInt();
            if(a<0)
                throw new NegativoException();
            else
                return a;
        }
        else
        {
            System.out.println("Qual o período em anos?");
            a = sc.nextInt();
            if(a<0)
                throw new NegativoException();
            else
                return a*12;
        }
    }
    private static double calculaMontante(double valorInicial, double taxaJuros, int periodo){
        return valorInicial+(valorInicial*taxaJuros)*periodo;
    }
    private static void exibeMontante(double montante, double valorInvestido, double juros){
        System.out.println("\n--- Retorno Final ---");
        System.out.printf("Montante: R$ %.2f\n", montante);
        System.out.printf("Valor Investido: R$ %.2f\n", valorInvestido);
        System.out.printf("Total em Juros: R$ %.2f\n", juros);
    }
}