public class Mensalidade {

    private double valor;
    private String dataVencimento;
    private boolean paga;

    public double getValor() {
        return this.valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDataVencimento() {
        return this.dataVencimento;
    }

    public void setDataVencimento(String dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public boolean isPaga() {
        return this.paga;
    }

    public void pagar() {
        this.paga = true;
    }

}