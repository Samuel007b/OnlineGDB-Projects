/* 
Conversor de pressão.
Detalhes: Converte psi para atm e Pa
*/

// Inclusão de biblioteca para manipular (arquivo de cabeçalho)
// entrada e saída
#include <stdio.h>

// Função principal de um código em C
int main() 
{ // Início
    /*
     Declaração de variáveis: associação de nomes e tipos com 
     posições (bytes) na memória principal.
     
      tipo <lista de variáveis>;
       -> tipo: tipo do dado que as variáveis irão armazenar, 
          podendo ser um tipo primitivo ou derivado.
       -> <lista de variáveis> -> identificadores de variáveis 
          separados por vírgula.
          *** identificadores são nomes únicos escritos com letras, 
              números e caractere de sublinhado (começando com letra).
      
      Tipos primitivos: int, float, double, char, _Bool e void
    */
    float psi, atm, pa;
    printf("Digite a pressão em psi: ");
    
    /*
     int scanf("expressão de controle", <lista de argumentos>);
      -> "expressão de controle": string que conterá códigos
         de formatação.
      -> <lista de argumentos> lista de endereços separados por
         vírgula.
         *** O número de códigos de formatação é igual ao número
             de argumentos.
             Ex: %d -> int, %f -> float, %c -> char, ...
     *** Retorna sucesso (número de atributos recebidos com sucesso) 
         ou fracasso (valor negativo).
    */
    scanf("%f", &psi);
    
    /*
     Operadores e expressões

     Atribuição:
     variavel = <valor>;
      -> variavel: identificador (nome) da variável
      -> <valor>: dado a ser atribuído (guardado) à 
         variável (constante, variável ou expressão)
         
     Expressões:
      As expressões são resolvidas da esquerda para a direita
      obedecendo a precedência entre operadores.
      
      precedência de operadores:
      () -> funções -> aritméticos -> relacionais -> lógicos
    
       Operadores aritméticos:
        *, /, % -> +, -
        
       Operadores relacionais:
        ==, !=, <, <=, >, >=
       
       Operadores lógicos
        ! -> && -> ||
       
    */
    atm = psi/14.7;
    pa = atm * 101325;
    
    /*
     int printf("expressão de controle", <lista de argumentos>);
      -> "expressão de controle": string que pode conter códigos
         de formatação.
      -> <lista de argumentos> lista de valores (constantes,
         variáveis ou expressões) a serem exibidos, sendo esses 
         separados por vírgula.
         *** O número de códigos de formatação é igual ao número
             de argumentos.
             Ex: %d -> int, %f -> float, %c -> char, ...
     *** Retorna sucesso (número de caracteres exibidos) ou 
         fracasso (valor negativo).
    */
    printf("%.1f psi = %.1f atm = %.1f Pa\n", psi, atm, pa);
} // Fim

