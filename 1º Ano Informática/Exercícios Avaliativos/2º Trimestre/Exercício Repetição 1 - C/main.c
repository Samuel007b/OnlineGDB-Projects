/*
Exercício Repetição 1 - 2º Trimestre
Alunos: Felipe Santos Oliveira
        Jean Souza Santos
        Larissa Pereira Santos
        Maria Clara Almeida Araújo
        Mary Indiny Alves Magalhães
        Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/

#include <stdio.h>
#include <ctype.h>

int main()
{
    char opcao;
    int parcelas, d;
    float valor, somatorio, produtorio;
    do
    {
        printf("\n----- Somatório e Produtório -----\n");
        printf("Digite [S] para calcular o somatório das parcelas;\n");
        printf("Digite [P] para calcular o produtório das parcelas;\n");
        printf("Digite [E] para encerrar o programa.\n");
        printf("Qual a sua opção? ");
        opcao = tolower(getchar());
        switch(opcao)
        {
            case 's':
            {
                do
                {
                    printf("\nQuantidade de parcelas: ");
                    scanf("%d", &parcelas);
                }while (parcelas<2);
                somatorio = 0;
                for(d=1; d<=parcelas; d++)
                {
                    printf("%dª parcela: ", d);
                    scanf("%g", &valor);
                    somatorio+=valor;
                }
                printf("\nO somatório dessas parcelas é igual a %g.\n", somatorio);
                break;
            }
            case 'p':
            {
                do
                {
                    printf("\nQuantidade de parcelas: ");
                    scanf("%d", &parcelas);
                }while (parcelas<2);
                produtorio = 1;
                for(d=1; d<=parcelas; d++)
                {
                    printf("%dª parcela: ", d);
                    scanf("%g", &valor);
                    produtorio*=valor;
                }
                printf("\nO produtório dessas parcelas é igual a %g.\n", produtorio);
                break;
            }
            case 'e':
            {
                printf("\nPrograma finalizado!");
                break;
            }
            default:
            {
                printf("\nOpção Inválida!\n");
                break;
            }
        }
        if (opcao!='\n')
            getchar();
    }while (opcao!='e');
}