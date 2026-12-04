/*
Exercício Repetição 2 - 2º Trimestre
Alunos: Ana Luiza Vieira Almeida
        David André Santos Oliveira
        Emanoel Mendes Pereira dos Santos
        Maria Clara Almeida Araújo
        Mary Indiny Alves Magalhães
        Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/
#include <stdio.h>
#include <math.h>
int main()
{
    int total_caes, d, caes_acima_peso=0, caes_peso_ideal=0, caes_abaixo_peso=0;
    float imcc, massa, altura, racao, racao_acima_peso=0, racao_peso_ideal=0, racao_abaixo_peso=0, imcc_acima_peso=0, imcc_peso_ideal=0, imcc_abaixo_peso=0;
    printf("---------- IMCC ----------\n\n");
    do
    {
        printf("Qual a quantidade de cachorros? ");
        scanf("%d", &total_caes);
    }while(total_caes<=0);
    printf("\n");
    for(d=1; d<=total_caes; d++)
    {
        do
        {
            printf("Peso do %dº cachorro (kg): ", d);
            scanf("%g", &massa);
        }while(massa<=0);
        do
        {
            printf("Altura (medida da nuca, ao longo da coluna, até a ponta da pata traseira) do %dº cachorro (m): ", d);
            scanf("%g", &altura);
        }while(altura<=0);
        imcc = massa/pow(altura, 2);
        racao = 15 * massa * (22/imcc);
        printf("O IMCC do %dº cachorro é igual a %g kg/m².\n", d, imcc);
        if (imcc>=24)
        {
            printf("O %dº cachorro está acima do peso.\n", d);
            caes_acima_peso+=1;
            imcc_acima_peso+=imcc;
            racao_acima_peso+=racao;
        }
        else if (imcc>=20)
        {
            printf("O %dº cachorro está com o peso ideal.\n", d);
            caes_peso_ideal+=1;
            imcc_peso_ideal+=imcc;
            racao_peso_ideal+=racao;
        }
        else
        {
            printf("O %dº cachorro está abaixo do peso.\n", d);
            caes_abaixo_peso+=1;
            imcc_abaixo_peso+=imcc;
            racao_abaixo_peso+=racao;
        }
        printf("A quantidade de ração diária recomendada para o %dº cachorro é de %g g/dia.\n\n", d, racao);
    }
    printf("---------- Relatório ----------\n");
    printf("\nCachorros acima do peso:\n");
    printf("Cerca de %d cachorros estão acima do peso ideal.\n", caes_acima_peso);
    if (caes_acima_peso>0)
    {
        printf("O IMCC médio dos cachorros acima do peso é igual a %g kg/m².\n", imcc_acima_peso/caes_acima_peso);
        printf("O consumo total diário de ração dos cachorros acima do peso é igual a %g g.\n", racao_acima_peso);
    }
    printf("\nCachorros com o peso ideal:\n");
    printf("Cerca de %d cachorros estão com o peso ideal.\n", caes_peso_ideal);
    if (caes_peso_ideal>0)
    {
        printf("O IMCC médio dos cachorros com o peso ideal é igual a %g kg/m².\n", imcc_peso_ideal/caes_peso_ideal);
        printf("O consumo total diário de ração dos cachorros com o peso ideal é igual a %g g.\n", racao_peso_ideal);
    }
    printf("\nCachorros abaixo do peso:\n");
    printf("Cerca de %d cachorros estão abaixo do peso ideal.\n", caes_abaixo_peso);
    if (caes_abaixo_peso>0)
    {
        printf("O IMCC médio dos cachorros abaixo do peso é igual a %g kg/m².\n", imcc_abaixo_peso/caes_abaixo_peso);
        printf("O consumo total diário de ração dos cachorros abaixo do peso é igual a %g g.", racao_abaixo_peso);
    }
}