#include <stdio.h>
int main()
{
    int i, tam, imin, j, aux;
    do
    {
        printf("Tamanho: ");
        scanf("%d", &tam);
    }while(tam<1);
    int vetor[tam];
    printf("Entrada de inteiros:\n");
    for(i=0; i<tam; i++)
    {
        printf("%dº inteiro: ", i+1);
        scanf("%d", &vetor[i]);
    }
    for(i=0; i<tam-1; i++)
    {
        imin = 1;
        for(j=i+1; j<tam; j++)
            if(vetor[imin]>vetor[j])
                imin = j;
        if(imin!=i)
        {
            aux = vetor[i];
            vetor[i] = vetor[imin];
            vetor[imin] = aux;
        }
    }
    printf("\nvetor = [");
    for(i=0; i<tam; i++)
        printf("%d, ", vetor[i]);
    printf("\b\b]\n\n");
}