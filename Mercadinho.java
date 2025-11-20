import java.util.ArrayList;

public class Mercadinho {

    private ArrayList<Cliente> clientes;

    public Mercadinho() {
        clientes = new ArrayList<>();
    }

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public double calcularTotal() {
        double total = 0;
        for (Cliente c : clientes) {
            total += c.calcularPagamento();
        }
        return total;
    }

    public void imprimirClientes() {
        for (Cliente c : clientes) {
            System.out.println(c.toString() + "\nValor final: " + c.calcularPagamento());
        }
    }
}