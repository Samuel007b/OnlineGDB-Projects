/*
Exercício do Slide 25: Programa principal de números complexos
@author samuelmiranda
*/
public class Main{
    public static void main(String[] args) {
        Complexo c1 = new Complexo(2,3); // Criação de um número complexo
        System.out.println("Parte real = " + c1.getParteReal() + " e parte imaginária = " + c1.getParteImaginaria()); // Exibindo número complexo
        // Resultado esperado:
        // Parte real = 2 e parte imaginária = 3
    }
    
}

