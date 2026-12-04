/*
Exercício Sequencial 1 - 1º Trimestre
Aluno: Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/

#include <stdio.h>

int main()
{
    int eletrons;
    float forca_eletrostatica, carga_teste_pC, carga_teste_C, campo_eletrico;
    
    printf("Quantidade de elétrons: ");
    scanf("%i", &eletrons);
    printf("Valor da força eletrostática (N): ");
    scanf("%g", &forca_eletrostatica);
    carga_teste_C = eletrons * 1.6e-19;
    carga_teste_pC = eletrons * 1.6e-7;
    campo_eletrico = forca_eletrostatica/carga_teste_C;
    printf("\nA carga de teste é de %g pC.\n", carga_teste_pC);
    printf("O campo elétrico é de %g N/C.", campo_eletrico);
}
