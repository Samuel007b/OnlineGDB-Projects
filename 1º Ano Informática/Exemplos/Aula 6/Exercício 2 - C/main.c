#include <stdio.h>
#include <ctype.h>

int main()
{
    char opcao;
    float v_inicial, v_final, aceleracao, tempo;
    do
    {
        printf("\n----- Movimento Retilíneo Uniformemente Variado -----\n");
        printf("\nDigite [i] para calcular a velocidade inicial (m/s);");
        printf("\nDigite [f] para calcular a velocidade final(m/s);");
        printf("\nDigite [a] para calcular a aceleração(m/s²);");
        printf("\nDigite [t] para calcular o tempo (s);");
        printf("\nDigite [s] para sair.");
        printf("\nQual a sua opção? ");
        opcao = tolower(getchar());
        switch(opcao)
        {
            case 'i':
            {
                printf("\nQual é a velocidade final (m/s)? ");
                scanf("%f", &v_final);
                printf("Qual é a aceleração (m/s²)? ");
                scanf("%f", &aceleracao);
                printf("Qual é o tempo (s)? ");
                scanf("%f", &tempo);
                v_inicial = v_final - aceleracao*tempo;
                printf("\nA velocidade inicial é igual a %g m/s.\n", v_inicial);
                break;
            }
            case 'f':
            {
                printf("\nQual é a velocidade inicial (m/s)? ");
                scanf("%f", &v_inicial);
                printf("Qual é a aceleração (m/s²)? ");
                scanf("%f", &aceleracao);
                printf("Qual é o tempo (s)? ");
                scanf("%f", &tempo);
                v_final = v_inicial + aceleracao*tempo;
                printf("\nA velocidade final é igual a %g m/s.\n", v_final);
                break;
            }
            case 'a':
            {
                printf("\nQual é a velocidade inicial (m/s)? ");
                scanf("%f", &v_inicial);
                printf("Qual é a velocidade final (m/s)? ");
                scanf("%f", &v_final);
                printf("Qual é o tempo (s)? ");
                scanf("%f", &tempo);
                aceleracao = (v_final-v_inicial) / tempo;
                printf("\nA aceleração é igual a %g m/s².\n", aceleracao);
                break;
            }
            case 't':
            {
                printf("\nQual é a velocidade inicial (m/s)? ");
                scanf("%f", &v_inicial);
                printf("Qual é a velocidade final (m/s)? ");
                scanf("%f", &v_final);
                printf("Qual é a aceleração (m/s²)? ");
                scanf("%f", &aceleracao);
                tempo = (v_final-v_inicial) / aceleracao;
                printf("\nO tempo é igual a %g s.\n", tempo);
                break;
            }
            case 's':
            {
                printf("\nPrograma finalizado!");
                break;
            }
            default:
            {
                printf("\nOpção Inválida!\n");
                break;
            }
        }
        if(opcao!='\n')
            getchar();
    }while(opcao!='s');
}