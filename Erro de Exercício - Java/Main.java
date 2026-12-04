// 1º: Falta "import java.util.Scanner;"
public class Main
{
    public static void Main(String[] args) // 2º: Escreve-se "main" (minúsculo)
    {
        Scanner meuscanner = new Scanner(System.in);
        do
        {
            System.out.println("Quantos anos você tem: ");
            int idade = meuscanner.nextInt(); // 3º: A variável 'idade' deveria ser informado antes do 'do-while'
            if (idade<16)
                System.out.println("Não pode votar");
            else if(idade>=18 && <70) // 4º: Deveria ser "else if(idade>=18 && idade<70)"
                System.out.println("Voto obrigatório");
            else{
                System.out.println("Voto facultativo");
            } // 5º: Não é necessário chaves após 'else' caso exista apenas uma única linha de comando
        }while(idade!=0); // 6º: O programa não especifica ao usuário como encerrar o programa
        sc.close(); // 7º: Deveria ser "meuscanner.close();"
    }
}
