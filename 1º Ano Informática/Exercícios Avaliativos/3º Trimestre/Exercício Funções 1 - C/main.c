/*
Exercício Funções 1 - 3º Trimestre
Alunos: Allefi Peniel Silva Mendes
        Emanuelle Ferraz de Oliveira
        Maria Clara Gomes Cardoso
        Ryanderson Henzyo Souza
        Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/

#include <stdio.h>
#include <stdbool.h>
typedef struct alu
{
    char nome[100];
    int idade;
    float nota;
}Aluno;
void entraAluno(Aluno *endAluno)
{
    printf("Nome: ");
    scanf("%[^\n]", endAluno->nome);
    while (true)
    {
        printf("Idade: ");
        scanf("%d", &endAluno->idade);
        if (endAluno->idade>0)
            break;
    }
    while (true)
    {
        printf("Nota (0-100): ");
        scanf("%f%*c", &endAluno->nota);
        if (endAluno->nota>=0 && endAluno->nota<=100)
            break;
    }
}
void saiAluno(Aluno aluno)
{
    printf("\nNome: %s", aluno.nome);
    printf("\nIdade: %d anos", aluno.idade);
    printf("\nNota: %.2f pts", aluno.nota);
}
void entraTurma(Aluno turma[], int quant_alunos)
{
    int i;
    for(i=0; i<quant_alunos; i++)
    {
        printf("\n%dº aluno:\n", i+1);
        entraAluno(&turma[i]);
    }
}
void saiTurma(Aluno turma[], int quant_alunos)
{
    int i;
    for(i=0; i<quant_alunos; i++)
    {
        printf("\n%dº aluno:", i+1);
        saiAluno(turma[i]);
        printf("\n");
    }
}
float mediaTurma(Aluno turma[], int quant_alunos)
{
    float soma=0;
    int i;
    for(i=0; i<quant_alunos; i++)
    {
        soma+=turma[i].nota;
    }
    return soma/quant_alunos;
}
Aluno encontraMenorNota(Aluno turma[], int quant_alunos)
{
    Aluno pior = turma[0];
    int i;
    for(i=1; i<quant_alunos; i++)
    {
        if((turma[i].nota)<(pior.nota))
            pior = turma[i];
    }
    return pior;
}
int main()
{
    int opcao;
    printf("\n---------- Enturmação de Alunos ----------\n\n");
    do
    {
        int quant_alunos=0;
        do
        {
            printf("Número de alunos: ");
            scanf("%d", &quant_alunos);
            if (quant_alunos<2)
                printf("Mínimo de dois alunos para formar uma turma.\n\n");
        }while(quant_alunos<2);
        Aluno novaTurma[quant_alunos];
        getchar();
        entraTurma(novaTurma, quant_alunos);
        do
        {
            
            printf("\nMenu:\n");
            printf("Digite [1] para entrar com nova turma;\n");
            printf("Digite [2] para obter média geral da turma;\n");
            printf("Digite [3] para encontrar o aluno com a menor nota;\n");
            printf("Digite [4] para encerrar o programa;\n");
            printf("Qual a sua opcão? ");
            scanf("%d", &opcao);
            switch(opcao)
            {
                case 1:
                {
                    printf("\n----- Nova turma -----\n\n");
                    break;
                }
                case 2:
                {
                    
                    printf("\nMédia geral da turma: %.2f pts.\n", mediaTurma(novaTurma, quant_alunos));
                    break;
                }
                case 3:
                {
                    printf("\nAluno com a pior nota:");
                    saiAluno(encontraMenorNota(novaTurma, quant_alunos));
                    printf("\n");
                    break;
                }
                case 4:
                {
                    printf("\nPrograma finalizado!");
                    break;
                }
                default:
                {
                    printf("\nOpcão Inválida!\n");
                }
            }
            if(opcao!='\n')
                getchar();
        }while(opcao!=1 && opcao!=4);
    }while(opcao!=4);
}