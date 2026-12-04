#include <stdio.h>
float Saque(float saldo, float saque)
{
    return saldo-saque;
}
float Deposito(float saldo, float deposito)
{
    return saldo+deposito;
}
int main()
{
    float saldo, saque, deposito;
    int opcao;
    printf("\n----- Saldo do Banco -----\n");
    printf("Informe seu saldo do banco (R$): ");
    scanf("%g", &saldo);
    do
    {
        printf("Digite [1] para calcular o saldo após um saque;\nDigite [2] para calcular o saldo após um depósito;\nDigite [3] para sair.");
        printf("\nQual a sua opcão? ");
        scanf("%d", &opcao);
        printf("\n");
        switch(opcao)
        {
            case 1:
            {
                do
                {
                    printf("Valor do saque (R$): ");
                    scanf("%g", &saque);
                    if(saque>saldo)
                        printf("Saque insuficiente!\n");
                }while(saque<0 || saque>saldo);
                saldo=Saque(saldo,saque);
                printf("Seu novo saldo é de R$ %.2f.\n\n", saldo);
                break;
            }
            case 2:
            {
                do
                {
                    printf("Valor do depósito (R$): ");
                    scanf("%g", &deposito);
                }while(deposito<0);
                saldo=Deposito(saldo,deposito);
                printf("Seu novo saldo é de R$ %.2f.\n\n", saldo);
                break;
            }
            case 3:
            {
                printf("Programa Finalizado!");
                break;
            }
            default:
                printf("Opção Inválida!\n");
        }
    }while(opcao!=3);
}