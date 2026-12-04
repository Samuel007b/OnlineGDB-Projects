#include <stdio.h>
float subtraiBdeA(float a, b)
{
    return a-b;
}
int main()
{
    float a, b;
    printf("Valor de a: ");
    scanf("%g", &a);
    printf("Valor de b: ");
    scanf("%g", &b);
    printf("%f - %f = %f\n", a, b, subtraiBdeA(a,b));
}