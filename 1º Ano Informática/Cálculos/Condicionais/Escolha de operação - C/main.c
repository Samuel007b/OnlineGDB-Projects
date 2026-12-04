#include <stdio.h>

int main()
{
    int elemento1, elemento2, resultado;
    char op;
    printf("Digite o primeiro numero: ");
    scanf("%d", &elemento1);
    printf("Digite o segundo numero: ");
    scanf("%d", &elemento2);
    printf("1- Se deseja somar.\n");
    printf("2- Se deseja subtrair.\n");
    printf("3- Se deseja multiplicar.\n");
    printf("4- Se deseja dividir.\n");
    printf("Qual a sua opção: ");
    getchar( );
    op = getchar( );
    switch(op)
    {
        case '1':
            resultado = elemento1 + elemento2;
            printf("%d + %d = %d\n", elemento1, elemento2, resultado);
            break;
        
        case '2':
            resultado = elemento1 - elemento2;
            printf("%d - %d = %d\n", elemento1, elemento2, resultado);
            break;

        case '3':
            resultado = elemento1 * elemento2;
            printf("%d * %d = %d\n", elemento1, elemento2, resultado);
            break;
        case '4':
            resultado = elemento1/elemento2;
            printf("%d / %d = %d\n", elemento1, elemento2, resultado);
            break;
        default:
            printf("Operação inexistente!\n");
    }
}