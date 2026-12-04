
/*
Arquivo: main.
Descrição: Conversão de unidades de presão.
*/
/*
Inclusão do arquivo de cabeçalho (biblioteca) com funções para manipulação da entrada e da saída padrão.
*/
#include <stdio.h>
int main()
{ //inicia o corpo da função
    float psi, atm, pa;
    printf("Pressão em libras por polegada quadrada: "); //função de exibição na tela
    scanf("%f", &psi);
    atm = psi / 14.7;
    pa = atm * 101325;
    printf("%g psi = %g atm = %g Pa\n", psi, atm, pa);
    printf("%g psi = %g atm\n", psi, atm);
    printf("%g psi = %g pa\n", psi, pa);
} //fim do corpo da função
