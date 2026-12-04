#include <stdio.h>
#include <stdlib.h>
struct tempo
{
    int horas;
    int minutos;
    int segundos;
};
int main( )
{
    struct tempo horario1, horario2;
    int primeiro, segundo, segundos;
    printf("Digite o 1º horário (hh:mm:ss): ");
    scanf("%i:%i:%i", &horario1.horas, &horario1.minutos, &horario1.segundos);
    printf("Digite o 2º horário (hh:mm:ss): ");
    scanf("%i:%i:%i", &horario2.horas, &horario2.minutos, &horario2.segundos);
    primeiro = horario1.horas*3600 + horario1.minutos*60 + horario1.segundos;
    segundo = horario2.horas*3600 + horario2.minutos*60 + horario2.segundos;
    segundos = abs(segundo-primeiro);
    printf("Existem %i segundos entre os horários informados.\n", segundos);
}