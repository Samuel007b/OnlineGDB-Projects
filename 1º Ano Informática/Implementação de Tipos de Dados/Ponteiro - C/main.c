#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>

int main()
{
    int inteiro, *ponteiro;
    ponteiro = &inteiro;
    printf("Inteiro: ");
    scanf("%d", ponteiro);
    
    printf("\ninteiro:\n");
    printf("Endereço = %p\n", &inteiro);
    printf("Conteúdo = %d\n", inteiro);
    printf("Tamanho = %lu\n", sizeof(inteiro));
    printf("\ninteiro:\n");
    printf("Endereço = %p\n", &inteiro);
    printf("Conteúdo = %d\n", inteiro);
    printf("Tamanho = %lu\n", sizeof(inteiro));
    printf("Conteúdo apontado = %d\n", *ponteiro);
}
