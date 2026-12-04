// Nota: 4/4
#include <stdio.h>
void preencheVetor(float vetor[], int tamanho)
{
    int i;
    for(i=0; i<tamanho; i++)
    {
        printf("%dº valor: ", i+1);
        scanf("%f", &vetor[i]);
    }
}
float valoresLimite(float vetor[], int tamanho, float limite)
{
    int numero=0, i;
    for(i=0; i<tamanho; i++)
    {
        if (vetor[i]<=limite)
            numero+=1;
    }
    return numero;
}
int main()
{
    int op, quantidade;
    printf("\n----- Contador de valores -----\n");
    do
    {
        do
        {
            printf("\nDigite o tamanho: ");
            scanf("%d", &quantidade);
        }while(quantidade<1);
        float vetor[quantidade];
        preencheVetor(vetor, quantidade);
        do
        {
            printf("\nMenu:\n1-Inserir novo vetor\n2-Contar menores ou iguais ao limite\n");
            printf("3-Sair\nOpção: ");
            scanf("%d", &op);
            if(op==2)
            {
                float limite;
                printf("\nDigite o limite: ");
                scanf("%f", &limite);
                printf("Existem %g valores menores ou iguais ao limite.\n", valoresLimite(vetor, quantidade, limite));
            }
        }while(op!=1&&op!=3);
    }while(op!=3);
}