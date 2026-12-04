#include <stdio.h>

int main()
{
    int n = -17;
    printf("Valor = %d, endereço = %u", n, &n);
    printf("\n\nEndereço em hexadecimal = %x\n", &n);
}