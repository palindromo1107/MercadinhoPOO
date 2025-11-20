public class ClienteVip extends Cliente {

    protected String NumCartao;

    public ClienteVip(String nome, double valorCompra, String NumCartao) {
        super(nome, valorCompra);
        this.NumCartao = NumCartao;
    }

    public double calcularPagamento() {
        // valor total menos os 10% do valor
        return valorDaCompra - (valorDaCompra * 0.1);
    }

    public String toString() {
        return "Nome: " + nome + "\nValor da compra: " + valorDaCompra + "\nNumero do cartão: " + NumCartao;
    }
}