#include <stdio.h>

int main()
{
    long fatorial, numero, i;
    char controle;
    do
    {
        printf("\n-----Fatorial-----\n");
        printf("Número: ");
        scanf("%ld", &numero);
        fatorial = 1;
        for(i=numero; i>1; i--)
            fatorial*=i;
        printf("%ld! = %ld.\n", numero, fatorial);
        getchar();
        printf("[Enter] para repetir ou outra entrada para encerrar... ");
        controle = getchar();
    }while(controle=='\n');
}