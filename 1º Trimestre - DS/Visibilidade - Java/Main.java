/*
Programa sobre Visibilidade de Classe
@author samuelmiranda
*/

import java.util.Scanner;
public class Main
{
    public static void main(String [] args){
        Teste a = new Teste();
        a.m1(5,3);
        System.out.println("Para o objeto a:");
        System.out.println(a);
        Teste b = new Teste();
        b.m1(9,7);
        System.out.println("Para o objeto b:");
        System.out.println(b);
    }
}
