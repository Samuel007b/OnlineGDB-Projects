// Nota: 4,5/5
#include <stdio.h>
int main()
{
    int d, equipamentos, leve=0, pesado=0;
    float massa, massa_geral=0, massa_leve=0, massa_pesado=0;
    do
    {
        printf("Qual a quantidade de equipamentos: ");
        scanf("%d", &equipamentos);
    }while (equipamentos<1);
    for(d=1; d<=equipamentos; d++)
    {
        do
        {
            printf("Peso do %dº equipamento (mais de 100 kg): ", d);
            scanf("%f", &massa);
        // '}while(massa<100);' para não considerar massas inválidas.
            massa_geral+=massa;
            if (massa<=1000)
            { // Esqueci das chaves
                leve+=1;
                massa_leve+=massa;
            } // Esqueci das chaves
            else
            { // Esqueci das chaves
                pesado+=1;
                massa_pesado+=massa;
            } // Esqueci das chaves
        }while(massa<100); // O resultado acaba saindo errado, pois mesmo que as massas forem menores que 100, o valor dessas massas inválidas serão consideradas.
    }
    printf("\nA massa média de todos os equipamentos é igual a %g kg.", massa_geral/equipamentos);
    printf("\nCerca de %d equipamentos são leves, possuindo uma massa média igual a %g kg entre eles.", leve, massa_leve/leve);
    printf("\nCerca de %d equipamentos são pesados, possuindo uma massa média igual a %g kg entre eles.", pesado, massa_pesado/pesado);
}

/*
Questão 2 (teste de Mesa) - Nota: 4,2(+1)/5
--> Esqueci de adicionar 4 linhas ao teste de mesa, pois o "for", quando muda de valor, necessita de uma linha específica para mostrar a mudança de valor,
além de que o último valor do "for", embora já não haja execução, também precisa ser exibido.
Nota Final: 9,7/10
*/