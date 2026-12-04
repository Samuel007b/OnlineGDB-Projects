#include <stdio.h>
int main()
{
    int d, W;
    float consumo, gasto, m, n;
    printf("Potência do chuveiro (W): ");
    scanf("%d", &W);
    printf("Duração média de um banho (min): ");
    scanf("%f", &m);
    printf("Número médio de banhos por dia: ");
    scanf("%f", &n);
    printf("Número de dias: ");
    scanf("%d", &d);
    consumo = W * m * n * d/60000;
    gasto = consumo * 1.12;
    printf("Consumo total = %g kWh\n", consumo);
    printf("Despeza total = %g reais\n", gasto);
}