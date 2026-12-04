/*
Uso do "this"
@author samuelmiranda
*/
class Teste
{
	private int x=1;
	private static int y=2;
	void m1(int x, int y) {
	    this.x=x; // Se for atributo de instância usa-se "this"
	    Teste.y=y; // Se for atributo estático usa-se o nome da classe
	}
	public String toString(){
	    return "x = "+x+" & y = "+y;
	}
}