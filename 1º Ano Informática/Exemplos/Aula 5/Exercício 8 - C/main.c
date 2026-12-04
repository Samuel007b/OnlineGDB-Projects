#include <stdio.h>

int main()
{
    char nome[100];
    int parcelas;
    float preco_vista, preco_final, valor_parcela;
    
    printf("Qual o nome do produto? ");
    scanf("%[^\n]", nome);
    printf("Qual o preço desse produto à vista (R$)? ");
    scanf("%g", &preco_vista);
    printf("Você deseja comprar o produto em 6 ou 12 parcelas? ");
    scanf("%i", &parcelas);
    
    if(parcelas==6)
        preco_final = preco_vista * 1.1;

    if(parcelas==12)
        preco_final = preco_vista * 1.2;

    valor_parcela = preco_final / parcelas;
    printf("\nO produto %s custará R$ %.2f ao todo e será dividido em %i vezes de R$ %.2f.", nome, preco_final, parcelas, valor_parcela);
}