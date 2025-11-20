public class ClienteRegular extends Cliente {

    public ClienteRegular(String nome, double valorCompra) {
        super(nome, valorCompra);
    }

    public double calcularPagamento() {
        return valorDaCompra;
    }

    public String toString() {
        return "Nome: " + nome + "\nValor da compra: " + valorDaCompra;
    }
}