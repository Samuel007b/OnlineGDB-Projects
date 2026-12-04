#include <stdio.h>

int main()
{
   float massa, peso1, peso2;
   const float G = 9.8;
   const float g = 1.6;
   printf ("Sua massa em quilogramas? ");
   scanf ("%f", &massa);
   peso1 = massa * G;
   peso2 = massa * g;
   printf("Seu peso na Terra é de %g N\n", peso1);
   printf("Seu peso na Lua é de %g N\n", peso2);
}