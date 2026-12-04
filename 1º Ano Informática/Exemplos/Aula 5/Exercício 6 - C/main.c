#include <stdio.h>
#include <math.h>

int main()
{
    float l, p, a, d;
    printf("Quantas unidades possui o lado do quadrado? ");
    scanf("%g", &l);
    p = 4*l;
    a = l*l;
    d = sqrt(2*l*l);
    printf("O quadrado possui de lado %g, possui P (perímetro) = %g, A (área) = %g e D (diagonal) = %g.",l, p, a, d);
}
