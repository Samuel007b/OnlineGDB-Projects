/*
Programa sobre Frações
@author samuelmiranda
*/

public class Fracao
{
    float numerador;
    float denominador;
    void mostrarFracao()
    {
        System.out.println("Fração = "+ numerador + "/" + denominador);
    }
    float mostrarResultado()
    {
        return numerador/denominador;
    }
}