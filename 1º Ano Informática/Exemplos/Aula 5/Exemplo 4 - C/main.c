#include <stdio.h>

int main()
{
   char a;
    printf("Digite um caractere e veja-o em decimal, octal e hexadecimal: ");
    scanf("%c",&a);
    printf("\n%c = %d dec., %o oct. e %x hex.\n", a, a, a, a);
}
