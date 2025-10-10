public class Produto implements Comparable<Produto> {
    private int idProduto;
    private String nome;
    private String tipoProduto;
    private Secao secao;
    private double margin;
    private Prateleira prateleira;

    public Produto(int idProduto, String nome, String tipoProduto, Secao secao, double margin, Prateleira prateleira) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.tipoProduto = tipoProduto;
        this.secao = secao;
        this.margin = margin;
        this.prateleira = prateleira;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoProduto() {
        return tipoProduto;
    }

    public void setTipoProduto(String tipoProduto) {
        this.tipoProduto = tipoProduto;
    }

    public Secao getSecao() {
        return secao;
    }

    public void setSecao(Secao secao) {
        this.secao = secao;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public Prateleira getPrateleira() {
        return prateleira;
    }

    public void setPrateleira(Prateleira prateleira) {
        this.prateleira = prateleira;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "idProduto=" + idProduto +
                ", nome='" + nome + '\'' +
                ", tipoProduto='" + tipoProduto + '\'' +
                ", secao=" + (secao != null ? secao.getNome() : "-") +
                ", margin=" + margin +
                ", prateleira=" + (prateleira != null ? prateleira.getLetra() : "-") +
                '}';
    }

    @Override
    public int compareTo(Produto o) {
        if (o == null) {
            return -1;
        }

        String nomeSecaoAtual = this.secao != null ? this.secao.getNome() : "";
        String nomeSecaoOutro = o.getSecao() != null ? o.getSecao().getNome() : "";
        int comparacao = nomeSecaoAtual.compareToIgnoreCase(nomeSecaoOutro);
        if (comparacao != 0) {
            return comparacao;
        }

        String letraPrateleiraAtual = this.prateleira != null ? this.prateleira.getLetra() : "";
        String letraPrateleiraOutro = o.getPrateleira() != null ? o.getPrateleira().getLetra() : "";
        comparacao = letraPrateleiraAtual.compareToIgnoreCase(letraPrateleiraOutro);
        if (comparacao != 0) {
            return comparacao;
        }

        String tipoAtual = this.tipoProduto != null ? this.tipoProduto : "";
        String tipoOutro = o.getTipoProduto() != null ? o.getTipoProduto() : "";
        comparacao = tipoAtual.compareToIgnoreCase(tipoOutro);
        if (comparacao != 0) {
            return comparacao;
        }

        String nomeAtual = this.nome != null ? this.nome : "";
        String nomeOutro = o.getNome() != null ? o.getNome() : "";
        comparacao = nomeAtual.compareToIgnoreCase(nomeOutro);
        if (comparacao != 0) {
            return comparacao;
        }

        return Integer.compare(this.idProduto, o.getIdProduto());
    }
}
