public class ClienteOuroVip extends ClienteVip {

    private String endereco;

    public ClienteOuroVip(String nome, double valorCompra, String NumCartao, String endereco) {
        super(nome, valorCompra, NumCartao);
        this.endereco = endereco;
    }

    public double calcularPagamento() {
        // valor total menos os 15% do valor
        return valorDaCompra - (valorDaCompra * 0.15);
    }

    public String toString() {
        return "Nome: " + nome + "\nValor da compra: " + valorDaCompra + "\nNumero do cartão: " + NumCartao
                + "\nEndereço: " + endereco;
    }
}