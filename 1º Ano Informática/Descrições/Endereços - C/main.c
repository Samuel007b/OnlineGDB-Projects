#include <stdio.h>

int main()
{
    double real;
    char caractere;
    int inteiro;
    printf("Valor real: ");
    scanf("%lf%*c", &real); // %*c --> desconsiderar o enter
    printf("\nreal:\n");
    printf("Endereço = %p\n", &real);
    printf("Tamanho = %lu bytes\n", sizeof(real));
    printf("Conteúdo = %g\n", real);
   
    printf("\nCaractere: ");
    scanf("%c", &caractere); // ou "caractere = getchar();"
    printf("\ncaractere:\n");
    printf("Endereço = %p\n", &caractere);
    printf("Tamanho = %lu bytes\n", sizeof(caractere));
    printf("Conteúdo = %c\n", caractere);
    
    printf("\nValor inteiro: ");
    scanf("%d%*c", &inteiro);
    printf("\ninteiro:\n");
    printf("Endereço = %p\n", &inteiro);
    printf("Tamanho = %lu bytes\n", sizeof(inteiro));
    printf("Conteúdo = %d\n", inteiro);
    
    char nome[100]; // [100] --> quantidade de caracteres disponíveis para a string, ou seja, 100-1 = 99
    printf("\nNome: ");
    scanf("%[^\n]", nome);
    printf("%s\n", nome);
}