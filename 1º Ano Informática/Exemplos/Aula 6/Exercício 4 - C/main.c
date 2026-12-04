#include <stdio.h>
#include <ctype.h>

int main()
{
    char opcao;
    int pos_elem, x, quantidade;
    float prim_elem, razao, a_x;
    do
    {
        printf("\n----- Progressão Aritmética -----\n");
        printf("Qual é o primeiro elemento da progressão? ");
        scanf("%f", &prim_elem);
        printf("Qual é a razão da progressão? ");
        scanf("%f", &razao);
        printf("Quantos elementos possui a sequência? ");
        scanf("%d", &quantidade);
        printf("A partir de qual elemento a progressão iniciará? ");
        scanf("%d%*c", &pos_elem);
        for(x=pos_elem; x<=quantidade+pos_elem-1; x++)
        {
            a_x = prim_elem + (x-1) * razao;
            printf("%dº elemento: %g\n", x, a_x);
        }
        
        do
        {
            printf("Deseja continuar [s/n]? ");
            opcao = getchar();
            if(opcao!='\n')
                getchar();
        }while(opcao!='n' && opcao != 's');
    }while(opcao!='n');
}