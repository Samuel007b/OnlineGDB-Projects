public class Conta{
    private double saldo=0;
    public void deposita(double valor){
        this.saldo+=valor;
    }
    public void saca(double valor) throws ContaExcecao{
        if(this.saldo<valor)
            throw new ContaExcecao();
        else
            this.saldo-=valor;
    }
    public double getSaldo(){
        return this.saldo;
    }
    
}