#include <stdio.h>

int main()
{
    int inteiro = 10;
    double real = 2.4e-5;
    
    
    printf("inteiro:\n");
    printf("Endereço = %p\n", &inteiro);
    printf("Tamanho = %lu bytes\n", sizeof(inteiro));
    printf("Conteúdo = %d\n", inteiro);
    
    printf("\nreal:\n");
    printf("Endereço = %p\n", &real);
    printf("Tamanho = %lu bytes\n", sizeof(real));
    printf("Conteúdo = %g\n", real);
    
    char simbolo;
    printf("Inteiro: ");
    scanf("%hhd", &simbolo);
    printf("simbolo:\n");
    printf("Endereço = %p\n", &simbolo);
    printf("Tamanho = %lu bytes\n", sizeof(simbolo));
    printf("Conteúdo = %hhd\n", simbolo);
    
    char letra
    int quant:
    printf("Caractere: ");
    scanf("%c", &letra);
    printf("%c car. = %d dec.\n", letra, letra);
    printf("Foram exibidos %d caracteres", quant);
}
