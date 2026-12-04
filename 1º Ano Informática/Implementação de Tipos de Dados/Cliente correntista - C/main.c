#include <stdio.h>
typedef struct pessoa
{
    int registro;
    char nome[100];
    char endereco[200];
    double saldo;
}Cliente; // Utilizando typedef para criar o tipo Cliente
int main()
{
    Cliente correntista;
    printf("----- Correntista -----\n");
    printf("Digite o n°. de registro: ");
    scanf("%i", &correntista.registro);
    getchar();
    printf("Digite o nome: ");
    scanf("%[^\n%*c]", correntista.nome);
    getchar();
    printf("Digite o endereço: ");
    scanf("%[^\n%*c]", correntista.endereco);
    printf("Digite o saldo: R$ ");
    scanf("%lf", &correntista.saldo);
    printf("\n----- Ficha do Correntista -----\n");
    printf("N° de registro: %i\nNome: %s\n", correntista.registro, correntista.nome);
    printf("Endereço: %s\nSaldo: R$ %.2lf\n", correntista.endereco, correntista.saldo);
}