#include <stdio.h>
#include <string.h>
int main()
{
    char nome[50], sobrenome[50], completo[79];
    printf("Nome: ");
    scanf("%[^\n]%*c", nome);
    printf("Sobrenome: ");
    scanf("%[^\n]", sobrenome);
    
    strcpy(completo, nome);
    strcat(completo, " ");
    strcat(completo, sobrenome);
    
    printf("Nome = %s\n", nome);
    printf("Sobrenome = %s\n", sobrenome);
    printf("Completo = %s\n", completo);
}
