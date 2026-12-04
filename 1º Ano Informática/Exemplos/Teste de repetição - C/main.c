#include <stdio.h>

int main()
{
    int i = 1;
    char ch = 'n';
    printf("Testando repetição\n");
    while((ch!='s')&&(ch!='S'))
    {
        printf("\nRepetição %i",i++);
        printf("\nDeseja sair [s/n]? ");
        ch = getchar();
        if(ch!='\n')
        getchar();
    }
}
