#include <stdio.h>
#include <math.h>

int main()
{
    float peso, altura, imc;
    printf("Informe o seu peso (kg): ");
    scanf("%g", &peso);
    printf("Informe a sua altura (m): ");
    scanf("%g", &altura);
    imc = peso / pow(altura,2);
    printf("\nSeu IMC é igual a %g.\n", imc);
    if (imc>=40)
        printf("Você está com obesidade grau III!");
    else if (imc>=35)
        printf("Você está com obesidade grau II!");
    else if (imc>=30)
        printf("Você está com obesidade grau I!");
    else if (imc>=25)
        printf("Você está com sobrepeso!");
    else if (imc>=18.5)
        printf("Você está com o peso ideal!");
    else
        printf("Você está abaixo do peso ideal!");
}