#include <stdio.h>

int main()
{
    float deslocamento, rotacoes, vazao, volume, tempo;
    printf("Informe o deslocamento volumétrico (cm³): ");
    scanf("%g", &deslocamento);
    printf("Informe a quantidade de rotações por minuto (rpm): ");
    scanf("%g", &rotacoes);
    printf("Qual o volume máximo do reservatório (L)? ");
    scanf("%g", &volume);
    vazao = deslocamento * rotacoes;
    tempo = volume*1000 / vazao;
    printf("Essa bomba possui uma vazão de %g cm³/min e leva %g min para encher o reservatório.", vazao, tempo);
}