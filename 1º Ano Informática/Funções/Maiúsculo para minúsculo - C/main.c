#include <stdio.h>
char minusculo(char simbolo)
{
    if(simbolo>='A' && simbolo<='Z')
        return simbolo - 'A' + 'a';
    return simbolo;
}
int main()
{
    char frase[50];
    printf("Frase: ");
    scanf("%[^\n]", &frase);
    printf("Resultado: ");
    int i;
    for(i=0; frase[i]!='\0'; i++)
        putchar(minusculo(frase[i]));
    putchar('\n');
}