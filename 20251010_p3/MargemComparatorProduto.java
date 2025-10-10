import java.util.Comparator;

/**
 * Comparator que mantém a ordenação por seção, prateleira e tipo e, dentro
 * de cada tipo, posiciona primeiro os produtos com maior margem de lucro.
 */
public class MargemComparatorProduto implements Comparator<Produto> {

    @Override
    public int compare(Produto p1, Produto p2) {
        if (p1 == null && p2 == null) {
            return 0;
        }
        if (p1 == null) {
            return 1;
        }
        if (p2 == null) {
            return -1;
        }

        String secao1 = p1.getSecao() != null ? p1.getSecao().getNome() : "";
        String secao2 = p2.getSecao() != null ? p2.getSecao().getNome() : "";
        int comparacao = secao1.compareToIgnoreCase(secao2);
        if (comparacao != 0) {
            return comparacao;
        }

        String prateleira1 = p1.getPrateleira() != null ? p1.getPrateleira().getLetra() : "";
        String prateleira2 = p2.getPrateleira() != null ? p2.getPrateleira().getLetra() : "";
        comparacao = prateleira1.compareToIgnoreCase(prateleira2);
        if (comparacao != 0) {
            return comparacao;
        }

        String tipo1 = p1.getTipoProduto() != null ? p1.getTipoProduto() : "";
        String tipo2 = p2.getTipoProduto() != null ? p2.getTipoProduto() : "";
        comparacao = tipo1.compareToIgnoreCase(tipo2);
        if (comparacao != 0) {
            return comparacao;
        }

        comparacao = Double.compare(p2.getMargin(), p1.getMargin());
        if (comparacao != 0) {
            return comparacao;
        }

        String nome1 = p1.getNome() != null ? p1.getNome() : "";
        String nome2 = p2.getNome() != null ? p2.getNome() : "";
        comparacao = nome1.compareToIgnoreCase(nome2);
        if (comparacao != 0) {
            return comparacao;
        }

        return Integer.compare(p1.getIdProduto(), p2.getIdProduto());
    }
}
