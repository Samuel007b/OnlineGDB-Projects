#include <stdio.h>

int main()
{
    float ftemp, ctemp;
    printf("Temperatura em graus Fahrenheit (ºF): ");
    scanf("%f", &ftemp);
    ctemp = (ftemp-32)/1.8;
    printf("Temperatura em graus Celsius é %gºC.\n", ctemp);
}
