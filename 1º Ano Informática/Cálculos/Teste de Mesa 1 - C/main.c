#include <stdio.h>
#include <math.h>
int main( )
{
    float potencia, resistencia, tensao, percentual;
    printf("Digite o valor da resistência (Ω): ");
    scanf("%f",&resistencia);
    printf("Digite a tensão original (V): ");
    scanf("%f",&tensao);
    potencia = pow(tensao,2)/resistencia;
    printf("A potência original é de %.2f W\n", potencia);
    printf("Digite a nova tensão (V): ");
    scanf("%f",&tensao);
    percentual = potencia;
    potencia = pow(tensao,2)/resistencia;
    percentual = (potencia - percentual)/percentual *100;
    printf("A nova potência é de %.2f W\n sofrendo alteração em %.1f %%\n", potencia, percentual);
}