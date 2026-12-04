#include <stdio.h>

int main()
{
    char nome[100];
    float salario;
    printf("Nome do funcionário: ");
    scanf("%[^\n]", nome); // %[^\n] --> armazena os caracteres até o \n (pula-linha)
    printf("Salário: R$ ");
    scanf("%f", &salario);
    printf("O funcionário %s recebe R$ %.2f\n.", nome, salario);
}
