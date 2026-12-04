/*
TAD para converter Milhas em Quilômetros e vice-versa
@author samuel miranda
*/
public class Util
{
    public static double converteMilhasEmKm(double milhas) {
        return milhas*1.60934;
    }
    public static double converteKmEmMilhas(double quilometros) {
        return quilometros/1.60934;
    }
}