#include <stdio.h>

int main()
{
    int d, disciplinas;
    float nota, soma;
    
    printf("----- Média Global -----\n");
    do
    {
        printf("Número de disciplinas: ");
        scanf("%d", &disciplinas);
    }while(disciplinas<2);
    
    soma = 0;
    printf("\nEntrada das notas:\n");
    for(d=1; d<=disciplinas; d++)
    {
        do
        {
            printf("%dª disciplina: ", d);
            scanf("%f", &nota);
        }while(nota<0 || nota>100);
        soma+=nota;
    }
    printf("\nMédia Global igual a %.2f.\n", soma/disciplinas);
}