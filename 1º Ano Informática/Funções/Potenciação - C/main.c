#include <stdio.h>
double absoluto(double valor)
{
	if(valor<0)
		return -valor;
	else
		return valor;
}
double potencia(double base, int expoente)
{
    int j;
    double resposta=1;
    for(j=0; j<absoluto(expoente); j++)
        resposta = resposta*base;
    if(expoente>=0)
        return resposta;
    return (1./resposta);
}
int main()
{
    double base;
	int expoente;
	printf("----- Cálculo de potências -----\n");
	printf("\nDigite a base: ");
	scanf("%lf", &base);
	printf("Digite o expoente: ");
	scanf("%d", &expoente);
	printf("\n----- Resultado -----\n");
	printf("%g^%d = %g\n", base, expoente, potencia(base, expoente));
}