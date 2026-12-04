#include <stdio.h>

int main()
{
    _Bool p, q, r;
    printf("p (1-V ou 0-F): ");
    scanf("%hhd", &p);
    printf("q (1-V ou 0-F): ");
    scanf("%hhd", &q);
    printf("r (1-V ou 0-F): ");
    scanf("%hhd", &r);
    printf("(r||!q)&&q||r= %hhd\n", ((p||!q)&&q||r));
}