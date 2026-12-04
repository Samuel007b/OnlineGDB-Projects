/*
Exercício Sequencial 3 - 1º Trimestre
Aluno: Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/

#include <stdio.h>

int main()
{
   float consumo_total, percentual_consumo_pico, tarifa_base, tarifa_pico, conta_total, conta_pico, conta_fora_pico, percentual_pico, percentual_fora_pico;
   
   printf("Qual é o consumo total (kWh): ");
   scanf("%f", &consumo_total);
   printf("Indique o percentual de consumo em horário de pico (%%): ");
   scanf("%f", &percentual_consumo_pico);
   printf("Qual a tarifa base (R$/kWh): ");
   scanf("%f", &tarifa_base);
   printf("Indique o percentual de acréscimo à tarifa base para o horário de pico (%%): ");
   scanf("%f", &tarifa_pico);
   conta_pico = percentual_consumo_pico/100 * consumo_total * tarifa_base * (1 + tarifa_pico / 100);
   conta_fora_pico = (1 - percentual_consumo_pico/100) * consumo_total * tarifa_base;
   conta_total = conta_pico + conta_fora_pico;
   percentual_pico = conta_pico / conta_total * 100;
   percentual_fora_pico = conta_fora_pico / conta_total * 100;
   printf("\nO valor total da conta foi de R$ %.2f.\n", conta_total);
   printf("O valor da conta dentro do horário de pico foi de R$ %.2f, o que corresponde a %.2f %% do valor total da conta.\n", conta_pico, percentual_pico);
   printf("O valor da conta fora do horário de pico foi de R$ %.2f, o que corresponde a %.2f %% do valor total da conta.", conta_fora_pico, percentual_fora_pico);
}