public abstract class Cliente {

    protected String nome;
    protected double valorDaCompra;

    public Cliente(String nome, double valorDaCompra) {
        this.valorDaCompra = valorDaCompra;
        this.nome = nome;
    }

    public abstract double calcularPagamento();

    public double getValorDaCompra() {
        return valorDaCompra;
    }

    public abstract String toString();
}