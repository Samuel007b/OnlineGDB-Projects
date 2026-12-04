// Nota: 4,6/5
#include <stdio.h>
typedef struct cor
{
    char material[100];
    float massa, calEspecifico, temperatura;
}Corpo;
void preencheCorpo(Corpo *endCorpo)
{
    printf("\nMaterial: ");
    scanf("%[^\n]", endCorpo->material);
    printf("Massa (g): ");
    scanf("%f", &endCorpo->massa);
    printf("Temperatura (°C): ");
    scanf("%f", &endCorpo->temperatura);
    printf("Calor específico: ");
    scanf("%f", &endCorpo->calEspecifico);
}
void imprimeCorpo(Corpo corpo)
{
    printf("Material: %s\n", corpo.material);
    printf("Massa: %.2f g\n", corpo.massa);
    printf("Temperatura: %.1f °C\n", corpo.temperatura);
    printf("Calor específico: %.3f\n", corpo.calEspecifico);
}
float temperaturaCorpo(Corpo *corpo, float nova_temperatura) // coloquei "... Corpo corpo ..."
{
    float diferenca, calor;
    diferenca = nova_temperatura - corpo->temperatura; // coloquei "... corpo.temperatura"
    calor = corpo->massa * corpo->calEspecifico * diferenca; // coloquei "... corpo.massa * corpo.calEspecifico ..."
    return calor;
}
int main()
{
    char op;
    Corpo novoCorpo;
    float temp;
    printf("\n----- Propriedades de Corpo -----\n");
    do
    {
        preencheCorpo(&novoCorpo);
        printf("\nDigite a nova temperatura (°C): ");
        scanf("%f", &temp);
        printf("\nA quantidade de calor é igual a %g cal.\n", temperaturaCorpo(&novoCorpo, temp)); // coloquei "... temperaturaCorpo(novoCorpo, temp)..."
        imprimeCorpo(novoCorpo);
        getchar();
        printf("\n[Enter] para repetir ou selecione outra tecla para sair... ");
        op = getchar();
    }while(op=='\n');
}