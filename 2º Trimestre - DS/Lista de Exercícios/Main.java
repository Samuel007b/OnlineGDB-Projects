public class Main
{
	public static void main(String[] args) {
        Conta minhaConta = new Conta();
        minhaConta.deposita(50);
        try{
            minhaConta.saca(100);
        }
        catch(ContaExcecao ce){
            System.out.println("Não há dinheiro disponível para este saque!");
        }
    }
}
