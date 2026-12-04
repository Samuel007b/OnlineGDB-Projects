#include <stdio.h>

int main()
{
    _Bool p, q;
    printf("----- P e Q -----\n");
    printf("0 = Falso, 1 = Verdadeiro\n");
    printf("P: ");
    scanf("%hhd", &p);
    printf("Q: ");
    scanf("%hhd", &q);
    printf("%hhd E %hhd = %hhd.\n", p, q, p&&q);
}
