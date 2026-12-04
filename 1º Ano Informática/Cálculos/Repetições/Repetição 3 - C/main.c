#include <stdio.h>

int main()
{
    char opcao;
    float medida;
    do
    {
        printf("Medida (m): ");
        scanf("%f", &medida);
        printf("%g m = %g km\n", medida, medida/1000);
        getchar(); // para não pular o Enter da última entrada
        printf("[Enter] para repetir ou outra entrada para encerrar... ");
        opcao = getchar();
    }
    while (opcao=='\n');
}