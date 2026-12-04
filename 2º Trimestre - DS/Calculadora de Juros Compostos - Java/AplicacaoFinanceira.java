/*
TAD  para representar aplicação financeira
@author samuelmiranda
*/
public class AplicacaoFinanceira {
    private double capitalInicial=-1;
    private double aporteMensal=-1;
    private double taxaJuros=-1;
    private int periodo=-1;
    private double montante=-1;
    private double juros;
    private double capitalInvestido;

    public double getCapitalInicial() {
        return capitalInicial;
    }

    public double getAporteMensal() {
        return aporteMensal;
    }

    public double getTaxaJuros() {
        return taxaJuros;
    }

    public int getPeriodo() {
        return periodo;
    }

    public double getMontante() {
        return montante;
    }

    public void setCapitalInicial(double capitalInicial) {
        this.capitalInicial = capitalInicial;
    }

    public void setAporteMensal(double aporteMensal) {
        this.aporteMensal = aporteMensal;
    }

    public void setTaxaJuros(double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    public void setMontante(double montante) {
        this.montante = montante;
    }

    public double getJuros() {
        return juros;
    }

    public double getCapitalInvestido() {
        return capitalInvestido;
    }

    public void setJuros(double juros) {
        this.juros = juros;
    }

    public void setCapitalInvestido(double capitalInvestido) {
        this.capitalInvestido = capitalInvestido;
    }
    
}