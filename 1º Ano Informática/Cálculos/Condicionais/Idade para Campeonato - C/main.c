#include <stdio.h>

int main()
{
    int idade;
    printf("Idade: ");
    scanf("%d", &idade);
    if (14<=idade && idade<=60)
        printf("Inscrito!\n");
    else
        printf("Recusado!\n");
}
