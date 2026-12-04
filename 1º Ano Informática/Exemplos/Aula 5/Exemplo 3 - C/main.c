#include <stdio.h>

int main()
{
   float base, altura, area;
    printf("------ Triângulo ------\n");
    printf("Digite a base (cm): ");
    scanf("%f",&base);
    printf("Digite a altura (cm): ");
    scanf("%f",&altura);
    area = base*altura/2;
    printf("Área = %.1f cm2.\n",area);
}
