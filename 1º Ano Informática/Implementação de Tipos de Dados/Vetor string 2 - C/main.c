#include <stdio.h>
#include <string.h>
int main()
{
    char str1[100], str2[100];
    printf("1ª frase: ");
    scanf("%[^\n]%*c", str1);
    printf("2ª frase: ");
    scanf("%[^\n]%*c", str2);
    int res = strcmp(str1, str2);
    if(res<0)
        printf("%s primeiro!\n", str1);
    else if(res>0)
        printf("%s primeiro!\n", str2);
    else
        printf("%s e %s são iguais!\n", str1, str2);
}