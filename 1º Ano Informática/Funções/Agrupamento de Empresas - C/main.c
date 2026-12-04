#include <stdio.h>
#include <string.h>
typedef struct uni
{
    char nome[50];
    float valor;
}Unidade;
void entraUnidade(Unidade *endUni)
{
    printf("Nome: ");
    scanf("%s", endUni -> nome);
    printf("Valor: R$ ");
    scanf("%f", &endUni -> valor);
}
void imprimeUnidade(Unidade unidade)
{
    printf("\n%s - R$ %.2f\n", unidade.nome, unidade.valor);
}
Unidade agrupaEmpresas(Unidade empresas[], int tamanho)
{
    Unidade final;
    int i;
    strcpy(final.nome, empresas[0].nome);
    final.valor = empresas[0].valor;
    for(i=1; i<tamanho; i++)
    {
        strcat(final.nome, " + ");
        strcat(final.nome, empresas[i].nome);
        final.valor+=empresas[i].valor;
    }
    return final;
}
int main()
{
    Unidade empresas[3];
    int i;
    for(i=0; i<3; i++)
    {
        printf("\n%dª empresa:\n", i+1);
        entraUnidade(&empresas[i]);
        getchar();
    }
    Unidade grupo = agrupaEmpresas(empresas, 3);
    imprimeUnidade(grupo);
}