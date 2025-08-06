package strategy;

public class ExemploUso {
    public static void main(String[] args) {
        Compra compra = new Compra();
        
        compra.setFormaPagamento(new PagamentoCartao());
        compra.finalizar(100.0);
        
        compra.setFormaPagamento(new PagamentoPix());
        compra.finalizar(100.0);
    }
}