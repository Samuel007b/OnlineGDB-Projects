#include <stdio.h>

int main()
{
    int conta = 0;
    do
        printf("%d\n", conta++);
    while(conta<3);
    printf("Acabou com %d!\n", conta);
}