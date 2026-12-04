#include <stdio.h>

int main()
{
    float salario, consumo, preco_kW, conta_inicial, conta_final;
    
    printf("Qual é o valor do salário mínimo (R$)? ");
    scanf("%g", &salario);
    printf("Quantidade de quilowatts consumidos (kW): ");
    scanf("%g", &consumo);
    preco_kW = salario/1000;
    conta_inicial = consumo * preco_kW;
    conta_final = conta_inicial * 0.9;
    printf("O valor a ser pago com desconto é de R$ %.2f.", conta_final);
}