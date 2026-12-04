// Nota: 2,7/3
#include <stdio.h>
#include <stdbool.h>
#include <ctype.h> // Não coloquei mas era opcional
float calculagramas(float libras)
{
    return libras*453.6;
}
float calculaoncas(float gramas) // coloquei "float calculaoncas(float libras)"
{
    return gramas/28.35;
    // coloquei "return libras*16;"
}
int main()
{
    float libras;
    char opcao;
    printf("\n----- Conversor de unidades (libras para gramas e onças) -----\n");
    while (true)
    {
        printf("\n");
        do
        {
            printf("Insira a massa em libras (lb): ");
            scanf("%f", &libras);
        }while(libras<=0);
        printf("Isso equivale a %g gramas e %g onças.\n", calculagramas(libras), calculaoncas(calculagramas(libras))); // coloquei "... calculaoncas(libras) ..."
        getchar();
        printf("\nDigite [S] para sair ou outra tecla para continuar... ");
        opcao=tolower(getchar());
        if (opcao=='s')
            break;
    }
}