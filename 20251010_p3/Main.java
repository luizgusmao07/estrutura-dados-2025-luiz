import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Secao secao1 = new Secao(1, "Bebidas");
        Prateleira prateleiraR = new Prateleira(1, "R");

        Produto produto1 = new Produto(1, "Coca-Cola", "Bebida", secao1, 0.30, prateleiraR);

        Secao secao2 = new Secao(2, "Biscoitos");
        Prateleira prateleiraC = new Prateleira(2, "C");

        Produto produto2 = new Produto(2, "Água e Sal", "Biscoito", secao2, 0.90, prateleiraC);

        Produto produto3 = new Produto(3, "Cream Cracker", "Biscoito", secao2, 1.10, prateleiraC);
        Produto produto4 = new Produto(4, "Suco de Laranja", "Bebida", secao1, 0.55, prateleiraR);

        ArvoreBinaria<Produto> arvoreProdutos = new ArvoreBinaria<>();
        arvoreProdutos.inserir(produto1);
        arvoreProdutos.inserir(produto2);
        arvoreProdutos.inserir(produto3);
        arvoreProdutos.inserir(produto4);

        System.out.println("Produtos na árvore em ordem (Comparable):");
        arvoreProdutos.imprimeEmOrdem();

        List<Produto> produtosOrdenados = new ArrayList<>();
        produtosOrdenados.add(produto1);
        produtosOrdenados.add(produto2);
        produtosOrdenados.add(produto3);
        produtosOrdenados.add(produto4);
        produtosOrdenados.sort(null);

        System.out.println("\nResumo da ordem natural (Comparable):");
        for (int i = 0; i < produtosOrdenados.size(); i++) {
            Produto produto = produtosOrdenados.get(i);
            System.out.printf("%d) %s%n", i + 1, produto);
        }

        produtosOrdenados.sort(new MargemComparatorProduto());

        System.out.println("\nProdutos ordenados por margem (MargemComparatorProduto):");
        for (int i = 0; i < produtosOrdenados.size(); i++) {
            Produto produto = produtosOrdenados.get(i);
            System.out.printf(
                    "%d) %s (%s) | Margem: %.2f%n",
                    i + 1,
                    produto.getNome(),
                    produto.getTipoProduto(),
                    produto.getMargin());
        }

    }
}
