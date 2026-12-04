#include <stdio.h>
int main()
{
    float si[2][3], x, y;
    int i, j;
    printf("------ Resolvendo sistemas lineares ------\n");
    printf("|ax + by = c\n");
    printf("|dx + ey = f\n\n");
    for(i=0; i<2; i++)
    {
        for(j=0; j<3; j++)
        {
            char coef = 'a'+3*i+j;
            do
            {
            printf("Digite o coeficiente %c: ", coef);
            scanf("%f",&si[i][j]);
            }while(si[i][j]==0 && coef!='c' && coef!='f');
        }
    }
    y = (si[0][0]*si[1][2]-si[0][2]*si[1][0]);
    if(!y)
        printf("\nNão há solução!\n");
    else
    {
        y = (si[0][0]*si[1][1]-si[0][1]*si[1][0]);
        x = (si[0][2]-si[0][1]*y)/si[0][0];
        printf("\n|%.2fx%+.2fy = %.2f\n|%.2fx%+.2fy = %.2f\n", si[0][0], si[0][1], si[0][2], si[1][0], si[1][1], si[1][2]);
        printf("\nA resolução é: x = %.2f e y = %.2f\n", x, y);
    }
}