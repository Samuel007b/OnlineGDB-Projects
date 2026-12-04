#include <stdio.h>
#include <math.h>

int main()
{
    /*
    1 nm = 10^-9m
    1 mm = 10^-3m
    Escreva um conversor de mm para nm
    */
    float nanometro, milimetro;
    printf("Digite o valor em milímetro (mm): ");
    scanf("%g", &milimetro);
    nanometro = milimetro / 1e-6;
    printf("Este valor é igual a %.0f nanômetros ou %g nm.", nanometro, nanometro);
}