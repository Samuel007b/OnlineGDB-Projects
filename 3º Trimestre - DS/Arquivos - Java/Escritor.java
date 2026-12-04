/*
Programa principal para escrever arquivo
@author samuelmiranda
*/
import java.io.FileOutputStream;
import java.io.PrintWriter;
public class Escritor
{
	public static void main(String[] args) {
		try {
		    FileOutputStream arquivo = new FileOutputStream("arquivo.txt");
		    PrintWriter pr = new PrintWriter(arquivo);
		    pr.println("L1C1; L1C2; L1C3");
		    pr.println("L2C1; L2C2; L2C3");
		    pr.println("L3C1; L3C2; L3C3");
		    pr.close();
		    arquivo.close();
		} catch(Exception e) {
		    System.out.println("Erro ao escrever o arquivo!");
		}
	}
}