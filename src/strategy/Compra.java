package strategy;

public class Compra {
    private FormaPagamento formaPagamento;
    
    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
    
    public void finalizar(double valor) {
        formaPagamento.pagar(valor);
    }
}