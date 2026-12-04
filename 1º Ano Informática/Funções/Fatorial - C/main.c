#include <stdio.h>
int fatorial(int numero)
{ // Início da função que calcula o fatorial
    int i;
    unsigned long result = 1; // Estas variáveis só existem nesta função
    for(i = numero; i > 1; i--)
        result*=i;
    return result;
}
int main() // Programa usando a função para calcular o fatorial
{
    char op;
    unsigned long num; // Esta variável só é reconhecida no main(-)
    do
    {
        printf("\nPrograma para calcular o fatorial\n");
        printf("Digite um número inteiro: ");
        scanf("%lu%*c", &num);
        printf("O fatorial de %lu é %u.\n", num, fatorial(num));
        printf("\n[Enter] para repetir ou outra tecla para encerrar...");
        op = getchar();
    }while(op=='\n');
}