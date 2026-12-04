#include <stdio.h>

int main()
{
    char produto[100];
    float preco_unidade, preco_total;
    int quantidade;
    printf("Qual o nome do produto? ");
    scanf("%[^\n]", produto);
    printf("Qual o preço unitário? R$ ");
    scanf("%f", &preco_unidade);
    printf("Quantas unidades você comprou? ");
    scanf("%d", &quantidade);
    preco_total = preco_unidade*quantidade;
    printf("\nO total gasto é de R$ %.2f com %s.\n", preco_total, produto);
}