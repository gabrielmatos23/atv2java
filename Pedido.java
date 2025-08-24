import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(String produto, int qtd, double preco) {
        itens.add(new ItemPedido(produto, qtd, preco));
    }

    public void removerItem(String produto) {
        itens.removeIf(item -> item.getProduto().equalsIgnoreCase(produto));
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void listarItens() {
        System.out.println("Itens do pedido:");
        for (ItemPedido item : itens) {
            System.out.println(item);
        }
        System.out.println("Total: " + valorTotal());
    }
}

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        pedido.adicionarItem("Chocolate", 2, 5.0);
        pedido.adicionarItem("Biscoito", 3, 3.0);
        pedido.adicionarItem("Refrigerante", 1, 7.5);

        pedido.listarItens();

        pedido.removerItem("Biscoito");

        System.out.println("\nApós remover 'Biscoito':");
        pedido.listarItens();
    }
}

