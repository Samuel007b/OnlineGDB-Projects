#include <stdio.h>
/*
tipo nome_funcao(<parâmetros>)
{
    instruções
}
tipo -> tipo do dado retornado pela função
nome_da_funcao -> nome dado a função, o qual deve ser um identificador válido em C
<parâmetros> -> lista opcional de prâmetros separados por vírgula, sendo cada parâmetro um tipo seguindo de um identificador
*/
double absoluto(double valor)
{
	if(valor<0)
		return -valor;
	else
		return valor;
}

void linha(int tamanho, char simbolo)
{
	int i;
	for (i=0; i<tamanho; i++)
		putchar(simbolo);
}

int main()
{
	
	double real, modulo;
	linha (50, '=');
	printf("\nDigite um valor real: ");
	scanf("%lf", &real);
	modulo = absoluto(real);
	printf("|%g| = %g\n", real, modulo);
	linha (30, '-');
}