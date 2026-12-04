#include <stdio.h>
#include <math.h>
double circulo(double raio)
{
    return pow(raio,2) * M_PI;
}
double retangulo(double base, double altura)
{
    return base*altura;
}
int main()
{
    double base, altura, raio, area;
    int opcao;
    do
    {
        printf("\n----- Área de círculo e retângulo -----\n");
        printf("\nDigite [1] para calcular a área de um  círculo;");
        printf("\nDigite [2] para calcular a área de um retângulo;");
        printf("\nDigite [3] para sair;");
        printf("\nQual a sua opcão? ");
        scanf("%d", &opcao);
        switch (opcao)
        {
            case 1:
            {
                do
                {
                    printf("Indique o raio do círculo (cm): ");
                    scanf("%lg", &raio);
                    area = circulo(raio);
                    printf("A área do círculo é igual a %g cm².\n", area);
                    break;
                }while(raio<=0);
            }
            case 2:
            {
                do
                {
                    printf("Indique a base do retângulo (cm): ");
                    scanf("%lg", &base);
                }while(base<=0);
                do
                {
                    printf("Indique a altura do retângulo (cm): ");
                    scanf("%lg", &altura);
                }while(altura<=0);
                area = retangulo(base, altura);
                printf("A área do retângulo é igual a %g cm².\n", area);
                break;
            }
            case 3:
            {
                printf("\nPrograma finalizado!");
                break;
            }
            default:
                printf("Opcão Inválida.\n");
        }
    }while(opcao!=3);
}