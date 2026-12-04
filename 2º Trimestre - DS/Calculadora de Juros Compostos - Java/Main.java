/*
Programa principal para execução de Calculadora de Juros Compostos
@author samuelmiranda
*/
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main(String[] args) {
        System.out.println("----- Calculadora de Juros Compostos -----");
        String entrada;
        char op=' ', opcao=' ';
        boolean erro;
        AplicacaoFinanceira af = new AplicacaoFinanceira();
        try(Scanner sc = new Scanner(System.in))
        {
            do
            {
                erro=false;
                try
                {
                    if(opcao==' ')
                        opcao = Menu(sc);
                    if(opcao!='S')
                    {
                        if(af.getMontante()==-1 && opcao!='M')
                        {
                            af.setMontante(insereMontante(sc));
                            sc.nextLine();
                        }
                        if(af.getCapitalInicial()==-1 && opcao!='C')
                        {
                            af.setCapitalInicial(insereCapitalInicial(sc));
                            sc.nextLine();
                        }
                        if(af.getAporteMensal()==-1 && opcao!='A')
                        {
                            af.setAporteMensal(insereAporteMensal(sc));
                            sc.nextLine();
                        }
                        if(af.getTaxaJuros()==-1 && opcao!='T')
                        {
                            af.setTaxaJuros(insereTaxaJuros(sc));
                            sc.nextLine();
                        }
                        if(af.getPeriodo()==-1 && opcao!='P')
                        {
                            af.setPeriodo(inserePeriodo(sc));
                            sc.nextLine();
                        }
                    }
                }
                catch(InputMismatchException ime)
                {
                    System.out.println("Número Inválido! Digite novamente.");
                    erro=true;
                }
                catch(NegativoException ne)
                {
                    System.out.println("Este valor não pode ser negativo! Digite novamente.");
                    erro=true;
                }
                catch(NuloException ne)
                {
                    System.out.println("Este valor não pode ser igual a zero! Digite novamente.");
                    erro=true;
                }
                try{
                    if(erro==false)
                    {
                        switch(opcao){
                            case 'M':
                            {
                                af.setMontante(calculaMontante(af.getCapitalInicial(), af.getAporteMensal(), af.getTaxaJuros(), af.getPeriodo()));
                                System.out.printf("\nO montante acumulado será de R$ %.2f.\n", af.getMontante());
                                break;
                            }
                            case 'C':
                            {
                                af.setCapitalInicial(calculaCapitalInicial(af.getMontante(), af.getAporteMensal(), af.getTaxaJuros(), af.getPeriodo()));
                                if(af.getCapitalInicial()<=0)
                                {
                                    System.out.println("\nNão é necessário capital inicial para se chegar ao montante desejado.");
                                    af.setCapitalInicial(0);  
                                }
                                else
                                {
                                    System.out.printf("\nO capital inicial deve ser igual a R$ %.2f.\n", af.getCapitalInicial());
                                }
                                break;
                            }
                            case 'A':
                            {
                                af.setAporteMensal(calculaAporteMensal(af.getMontante(), af.getCapitalInicial(), af.getTaxaJuros(), af.getPeriodo()));
                                if(af.getAporteMensal()<=0)
                                {
                                    System.out.println("\nNão são necessários aportes mensais para se chegar ao montante desejado.");
                                    af.setAporteMensal(0);
                                }
                                else
                                    System.out.printf("\nO aporte mensal deve ser igual a R$ %.2f.\n", af.getAporteMensal());
                                break;
                            }
                            case 'T':
                            {
                                af.setTaxaJuros(calculaTaxaJuros(af.getMontante(), af.getCapitalInicial(), af.getAporteMensal(), af.getPeriodo()));
                                if(af.getTaxaJuros()<=0)
                                {
                                    System.out.println("\nNão é necessário nenhuma rentabilidade para se chegar ao montante desejado.");
                                    af.setTaxaJuros(0);
                                }
                                else
                                    System.out.printf("\nA taxa de juros deve ser igual a aproximadamente %.2f%% ao mês, o que equivale a uma taxa de juros de %.2f%% ao ano.\n", af.getTaxaJuros()*100, (Math.pow(1+af.getTaxaJuros(), 12)-1)*100);
                                break;
                            }
                            case 'P':
                            {
                                af.setPeriodo(calculaPeriodo(af.getMontante(), af.getCapitalInicial(), af.getAporteMensal(), af.getTaxaJuros()));
                                if(af.getPeriodo()<=0)
                                {
                                    System.out.printf("\nNão é necessário nenhum período pois o montante desejado já foi alcançado.");
                                    af.setPeriodo(0);
                                }
                                else
                                    System.out.println("\nO período será igual a "+af.getPeriodo()+" meses, o que equivale a "+af.getPeriodo()/12+" anos e "+af.getPeriodo()%12+" meses.");
                                
                                break;
                            }
                            case 'S':
                            {
                                System.out.println("Cálculo encerrado!");
                                break;
                            }
                            default:
                                break;
                        }
                        if(opcao!='S')
                        {
                            af.setCapitalInvestido(af.getCapitalInicial()+af.getAporteMensal()*af.getPeriodo());
                            af.setMontante(calculaMontante(af.getCapitalInicial(), af.getAporteMensal(), af.getTaxaJuros(), af.getPeriodo()));
                            af.setJuros(af.getMontante()-af.getCapitalInvestido());
                            exibeMontante(af.getMontante(), af.getCapitalInvestido(), af.getJuros());
                        }
                        opcao=' ';
                        System.out.println("\nDigite [S] para sair ou outra tecla para continuar...");
                        entrada = sc.nextLine();
                        op = entrada.charAt(0);
                        af = new AplicacaoFinanceira();
                        if(op=='S'||op=='s')
                            System.out.println("Calculadora finalizada!");
                    }
                }
                catch(NuloException ne)
                {
                    System.out.println("Os valores do capital inicial e do aporte mensal não podem ser iguais a zero simultaneamente! Refaça o cálculo.");
                    erro=true;
                    af.setCapitalInicial(-1);
                    af.setAporteMensal(-1);
                }
                if(erro==true)
                    sc.nextLine();
            }while(erro==true || (op!='S'&&op!='s'));
        }
    }
    private static double insereMontante(Scanner sc) throws NegativoException, NuloException{
        double a;
        System.out.println("Qual o montante desejado (R$)?");
        a = sc.nextDouble();
        if(a<0)
            throw new NegativoException();
        else if(a==0)
            throw new NuloException();
        return a;
    }
    private static double insereCapitalInicial(Scanner sc) throws NegativoException{
        double a;
        System.out.println("Qual o capital inicial (R$)?");
        a = sc.nextDouble();
        if(a<0)
            throw new NegativoException();
        return a;
    }
    private static double insereAporteMensal(Scanner sc) throws NegativoException{
        double a;
        System.out.println("Qual o aporte mensal (R$)?");
        a = sc.nextDouble();
        if(a<0)
            throw new NegativoException();
        return a;
    }
    private static double insereTaxaJuros(Scanner sc) throws NegativoException, NuloException{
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
            else if(a==0)
                throw new NuloException();
            else
                return a/100;
        }
        else
        {
            System.out.println("Qual a taxa de juros anual (%)?");
            a = sc.nextFloat();
            if(a<0)
                throw new NegativoException();
            else if(a==0)
                throw new NuloException();
            else
                return Math.pow(1+a/100, 1.0/12.0)-1;
        }
    }
    private static int inserePeriodo(Scanner sc) throws NegativoException, NuloException{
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
            else if(a==0)
                throw new NuloException();
            else
                return a;
        }
        else
        {
            System.out.println("Qual o período em anos?");
            a = sc.nextInt();
            if(a<0)
                throw new NegativoException();
            else if(a==0)
                throw new NuloException();
            else
                return a*12;
        }
    }
    private static double calculaMontante(double capitalInicial, double aporteMensal, double taxaJuros, int periodo) throws NuloException{
        if(capitalInicial==0 && aporteMensal==0)
            throw new NuloException();
        return capitalInicial*Math.pow((1+taxaJuros),periodo)+aporteMensal*(Math.pow((1+taxaJuros),periodo)-1)/taxaJuros;
    }
    private static double calculaCapitalInicial(double montante, double aporteMensal, double taxaJuros, int periodo){
        return (montante-aporteMensal*(Math.pow((1+taxaJuros),periodo)-1)/taxaJuros)/Math.pow((1+taxaJuros),periodo);
    }
    private static double calculaAporteMensal(double montante, double capitalInicial, double taxaJuros, int periodo){
        return (taxaJuros*(montante-capitalInicial*Math.pow((1+taxaJuros),periodo)))/(Math.pow((1+taxaJuros),periodo)-1);
    }
    public static double calculaTaxaJuros(double montante, double capitalInicial, double aporteMensal, int periodo) throws NuloException{
        if(capitalInicial==0 && aporteMensal==0)
            throw new NuloException();
        double i=0.01;
        double erro=1e-6;
        for (int iter = 0; iter < 1000000; iter++) {
            double f = capitalInicial*Math.pow(1+i,periodo)+aporteMensal*((Math.pow(1+i,periodo)-1)/i)-montante;
            double f1 = capitalInicial*periodo*Math.pow(1+i,periodo-1)+aporteMensal*((i*periodo*Math.pow(1+i,periodo-1)-((Math.pow(1+i,periodo)-1)))/(i*i));
            double novoI = i-f/f1;
            if(Math.abs(novoI-i)<erro)
                return novoI;
            i = novoI;
        }
        return i;
    }
    private static int calculaPeriodo(double montante, double capitalInicial, double aporteMensal, double taxaJuros) throws NuloException{
        if(capitalInicial==0 && aporteMensal==0)
            throw new NuloException();
        double a = (montante*taxaJuros+aporteMensal)/(capitalInicial*taxaJuros+aporteMensal);
        double b = taxaJuros+1;
        int c = (int) (Math.log10(a) / Math.log10(b));
        return c;
    }
    private static void exibeMontante(double montante, double capitalInvestido, double juros){
        System.out.println("--- Retorno Final ---");
        System.out.printf("Montante: R$ %.2f\n", montante);
        System.out.printf("Capital Investido: R$ %.2f\n", capitalInvestido);
        System.out.printf("Total em Juros: R$ %.2f\n", juros);
    }
    private static char Menu(Scanner sc){
        String entrada;
        char op;
        System.out.println("\n--- Opção de Cálculo ---");
        System.out.println("Digite [M] para calcular montante;");
        System.out.println("Digite [C] para calcular capital inicial;");
        System.out.println("Digite [A] para calcular aporte;");
        System.out.println("Digite [T] para calcular taxa de juros;");
        System.out.println("Digite [P] para calcular período;");
        System.out.println("Digite [S] para sair;");
        do{
            System.out.println("Qual a sua opção?");
            entrada = sc.nextLine();
            op = entrada.charAt(0);
            if((op!='m' && op!='M')&&(op!='c' && op!='C')&&(op!='a' && op!='A')&&(op!='t' && op!='T')&&(op!='p' && op!='P')&&(op!='s' && op!='S'))
                System.out.println("Opção Inválida!");
        }while((op!='m' && op!='M')&&(op!='c' && op!='C')&&(op!='a' && op!='A')&&(op!='t' && op!='T')&&(op!='p' && op!='P')&&(op!='s' && op!='S'));
        if(op=='m')
            op='M';
        else if(op=='c')
            op='C';
        else if(op=='a')
            op='A';
        else if(op=='t')
            op='T';
        else if(op=='p')
            op='P';
        else if(op=='s')
            op='S';
        return op;
    }
}