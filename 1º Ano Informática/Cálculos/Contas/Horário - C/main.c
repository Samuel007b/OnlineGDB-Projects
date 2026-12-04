#include <stdio.h>

int main()
{
    int horas, minutos, total_mins;
    int quant;
    printf("Horário (hh:mm): ");
    quant=scanf("%d:%d", &horas, &minutos);
    if(quant==2)
    {
        total_mins=horas*60+minutos;
        printf("São %d minutos do dia!\n", total_mins);
    }
    else
    printf("Erro de formato!\n");
   
}