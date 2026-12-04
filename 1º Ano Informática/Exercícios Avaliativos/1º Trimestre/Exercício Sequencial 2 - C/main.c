/*
Exercício Sequencial 2 - 1º Trimestre
Aluno: Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/

#include <stdio.h>

int main()
{
   float potencia, eficiencia, carga_termica, capacidade, tempo;
   
   printf("Potência do compressor (kW): ");
   scanf("%g", &potencia);
   printf("Eficiência do ciclo de refrigeração (%%): ");
   scanf("%g", &eficiencia);
   printf("Carga térmica de um ambiente (kcal): ");
   scanf("%g", &carga_termica);
   capacidade = eficiencia / 100 * potencia * 860;
   tempo = carga_termica / capacidade;
   printf("\nA capacidade de refrigeração do sistema é de %g kcal/h.\n", capacidade);
   printf("O tempo necessário de refrigeração do ambiente é de %g horas.", tempo);
}
