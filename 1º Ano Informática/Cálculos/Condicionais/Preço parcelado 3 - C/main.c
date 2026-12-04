#include <stdio.h>

int main()
{
    int vezes;
    float preco, parcela;
    printf("Qual é o valor do produto à vista (R$)? ");
    scanf("%f", &preco);
    printf("Em quantas parcelas você deseja comprar esse produto? ");
    scanf("%d", &vezes);
    if (vezes > 12)
    {
        preco = preco * (1 + vezes * 0.02);
        parcela = preco / vezes;
        printf("\nO valor de cada parcela é de R$ %.2f.", parcela);
    }
    else if (vezes > 6)
    {
        preco = preco * (1 + vezes * 0.01);
        parcela = preco / vezes;
        printf("\nO valor de cada parcela é de R$ %.2f.", parcela);
    }
    else if (vezes > 1)
    {
        preco = preco * (1 + vezes * 0.05);
        parcela = preco / vezes;
        printf("\nO valor de cada parcela é de R$ %.2f.", parcela);
    }
    else
        preco = preco * 0.9;
    printf("\nO preço final do produto será de R$ %.2f.", preco);
}