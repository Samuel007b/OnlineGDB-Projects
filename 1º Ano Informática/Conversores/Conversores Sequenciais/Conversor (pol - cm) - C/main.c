#include <stdio.h>
int main()
{
    float pol, cm;
    printf("Valor em polegadas: ");
    scanf("%f", &pol);
    cm = 2.54 * pol;
    printf("%g\" = %g cm\n", pol, cm);
}
