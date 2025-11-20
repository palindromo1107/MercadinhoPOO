public class Main {
    public static void main(String[] args) {

        Mercadinho mercado = new Mercadinho();

        mercado.adicionarCliente(new ClienteRegular("Ana", 100.0));
        mercado.adicionarCliente(new ClienteVip("Bruno", 200.0, "12345"));
        mercado.adicionarCliente(new ClienteOuroVip("Carla", 300.0, "98765", "Rua A, 123"));

        mercado.imprimirClientes();

        System.out.println("\nValor total das compras: " + mercado.calcularTotal());
    }
}