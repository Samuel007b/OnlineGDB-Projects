#include <stdio.h>

int main()
{
    float preço_dólar, preço_real, cotação, taxa_importação, taxa_ganho;
    printf("Preço do produto em dólar (U$): ");
    scanf("%f", &preço_dólar);
    printf("Câmbio atual do dólar em real (R$): ");
    scanf("%f", &cotação);
    printf("Percentual de ganho almejado: ");
    scanf("%f", &taxa_ganho);
    taxa_importação = 1.6;
    preço_real = preço_dólar * cotação * taxa_importação * (taxa_ganho/100+1);
    printf("Valor final do produto = R$ %g.\n", preço_real);
}