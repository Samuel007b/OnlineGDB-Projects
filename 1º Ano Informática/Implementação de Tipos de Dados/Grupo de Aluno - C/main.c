#include <stdio.h>
typedef struct aluno
{
    char nome[50];
    float nota;
}Aluno;
int main()
{
    Aluno grupo[3];
    int i;
    for (i=0; i<3; i++)
    {
        printf("\n----- %dº aluno -----\n", i+1);
        printf("Nome: ");
        scanf("%[^\n]%*c", grupo[i].nome);
        printf("Nota: ");
        scanf("%f%*c", &grupo[i].nota);
    }
    printf("\n----- Relatório do grupo -----\n");
    for(i=0; i<3; i++)
        printf("%s - nota igual a %.1f.\n", grupo[i].nome, grupo[i].nota);
}