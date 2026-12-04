#include <stdio.h>
#include <math.h>
float Circulo(float raio)
{
    return pow(raio,2)*M_PI;
}
float Retangulo(float base, float altura)
{
    return base*altura;
}
float Triangulo(float base, float altura)
{
    return base*altura/2;
}
int main()
{
    float cir_raio, cir_area, tri_base, tri_altura, tri_area, ret_base, ret_altura, ret_area;
    int opcao;
    do
    {
        printf("\n----- Área de polígonos -----\n");
        printf("Digite [1] para calcular a área de um círculo;\nDigite [2] para calcular a área de um retângulo;\nDigite [3] para calcular a área de um triângulo;\nDigite [4] para sair.");
        printf("\nQual a sua opcão? ");
        scanf("%d", &opcao);
        switch(opcao)
        {
            case 1:
            {
                printf("\nCírculo:\n");
                do
                {
                printf("Indique o raio do círculo (cm): ");
                scanf("%g", &cir_raio);
                }while(cir_raio<0);
                cir_area = Circulo(cir_raio);
                printf("A área desse círculo é igual a %g cm².\n", cir_area);
                break;
            }
            case 2:
            {
                printf("\nRetângulo:\n");
                do
                {
                printf("Indique a base do retângulo (cm): ");
                scanf("%g", &ret_base);
                }while(ret_base<0);
                do
                {
                printf("Indique a altura do retângulo (cm): ");
                scanf("%g", &ret_altura);
                }while(ret_altura<0);
                ret_area = Retangulo(ret_base, ret_altura);
                printf("A área desse retângulo é igual a %g cm².\n", ret_area);
                break;
            }
            case 3:
            {
                printf("\nTriângulo:\n");
                do
                {
                printf("Indique a base do triângulo (cm): ");
                scanf("%g", &tri_base);
                }while(tri_base<0);
                do
                {
                printf("Indique a altura do triângulo (cm): ");
                scanf("%g", &tri_altura);
                }while(tri_altura<0);
                tri_area = Triangulo(tri_base, tri_altura);
                printf("A área desse triângulo é igual a %g cm².\n", tri_area);
                break;
            }
            case 4:
            {
                printf("Programa Finalizado!");
                break;
            }
            default:
                printf("Opção Inválida!\n");
        }
    }while(opcao!=4);
}