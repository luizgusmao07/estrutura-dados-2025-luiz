import java.util.Comparator;

/**
 * Implementação de uma Árvore Binária de Busca que utiliza Comparator.
 * Esta versão permite usar critérios de comparação diferentes do Comparable natural.
 * 
 * @author Baseado na implementação original
 * @version 2025.09.21
 */
public class ArvoreBinariaAlternativa<T> {
    private NodoArvore<T> raiz;
    private Comparator<T> comparator;

    /**
     * Construtor da árvore que aceita um Comparator.
     * @param comparator O comparator a ser usado para ordenação
     */
    public ArvoreBinariaAlternativa(Comparator<T> comparator) {
        this.raiz = null;
        this.comparator = comparator;
    }

    // --- MÉTODO DE INSERÇÃO ---

    /**
     * Método público para inserir um novo valor na árvore.
     * Ele chama o método auxiliar recursivo para encontrar a posição correta.
     *
     * @param objeto O objeto a ser inserido.
     */
    public void inserir(T objeto) {
        this.raiz = inserirRecursivo(this.raiz, objeto);
    }

    /**
     * Método auxiliar recursivo para inserir um novo nó.
     *
     * @param noAtual O nó raiz da subárvore atual.
     * @param objeto  O objeto a ser inserido.
     * @return O nó raiz da subárvore modificada.
     */
    private NodoArvore<T> inserirRecursivo(NodoArvore<T> noAtual, T objeto) {
        // Caso base: se a árvore (ou subárvore) estiver vazia, cria o novo nó.
        if (noAtual == null) {
            return new NodoArvore<>(objeto);
        }

        // Uso do Comparator em vez do compareTo
        int comparacao = comparator.compare(noAtual.objeto, objeto);
        
        // Caso recursivo: desce na árvore
        if (comparacao >= 1) {
            noAtual.filhoEsquerda = inserirRecursivo(noAtual.filhoEsquerda, objeto);
        } else if (comparacao < 1) {
            noAtual.filhoDireita = inserirRecursivo(noAtual.filhoDireita, objeto);
        }

        // Se o valor já existe, não faz nada e retorna o nó como está.
        return noAtual;
    }

    // --- MÉTODO DE PESQUISA ---

    /**
     * Método público para pesquisar um valor na árvore.
     * 
     * @param objeto O objeto a ser procurado.
     * @return O nó que contém o objeto, ou null se não for encontrado.
     */
    public NodoArvore<T> pesquisa(T objeto) {
        return pesquisaRecursivo(this.raiz, objeto);
    }

    /**
     * Método auxiliar recursivo para buscar um valor.
     *
     * @param noAtual O nó raiz da subárvore de busca.
     * @param objeto  O objeto a ser procurado.
     * @return O nó encontrado ou null.
     */
    private NodoArvore<T> pesquisaRecursivo(NodoArvore<T> noAtual, T objeto) {
        if (noAtual == null) {
            return null;
        }

        int comparacao = comparator.compare(noAtual.objeto, objeto);
        
        if (comparacao == 0) {
            return noAtual;
        } else if (comparacao >= 1) {
            return pesquisaRecursivo(noAtual.filhoEsquerda, objeto);
        } else {
            return pesquisaRecursivo(noAtual.filhoDireita, objeto);
        }
    }

    // --- MÉTODO DE REMOÇÃO ---

    /**
     * Método público para remover um valor da árvore.
     * 
     * @param objeto O objeto a ser removido.
     */
    public void remover(T objeto) {
        this.raiz = removerRecursivo(this.raiz, objeto);
    }

    /**
     * Método auxiliar recursivo para remover um nó da árvore.
     * 
     * @param noAtual O nó raiz da subárvore atual.
     * @param objeto O objeto a ser removido.
     * @return O nó raiz da subárvore modificada.
     */
    private NodoArvore<T> removerRecursivo(NodoArvore<T> noAtual, T objeto) {
        // Caso base: se a árvore estiver vazia ou o nó não for encontrado.
        if (noAtual == null) {
            return null;
        }

        int comparacao = comparator.compare(noAtual.objeto, objeto);

        // Procura o nó a ser removido
        if (comparacao > 0) {
            noAtual.filhoEsquerda = removerRecursivo(noAtual.filhoEsquerda, objeto);
            return noAtual;
        } else if (comparacao < 0) {
            noAtual.filhoDireita = removerRecursivo(noAtual.filhoDireita, objeto);
            return noAtual;
        } else { // O nó foi encontrado.
            // Caso 1: Nó com no máximo um filho.
            if (noAtual.filhoEsquerda == null) {
                return noAtual.filhoDireita;
            } else if (noAtual.filhoDireita == null) {
                return noAtual.filhoEsquerda;
            }

            // Caso 2: Nó com dois filhos.
            // Encontra o menor valor na subárvore direita (sucessor).
            T menorValor = encontrarMenorValor(noAtual.filhoDireita);
            noAtual.objeto = menorValor;

            // Remove o sucessor da sua posição original.
            noAtual.filhoDireita = removerRecursivo(noAtual.filhoDireita, menorValor);
            return noAtual;
        }
    }

    /**
     * Encontra o menor valor em uma subárvore.
     * 
     * @param no O nó raiz da subárvore.
     * @return O objeto do nó com o menor valor.
     */
    private T encontrarMenorValor(NodoArvore<T> no) {
        if (no.filhoEsquerda == null) {
            return no.objeto;
        } else {
            return encontrarMenorValor(no.filhoEsquerda);
        }
    }

    // --- MÉTODOS DE IMPRESSÃO (CAMINHAMENTO) ---

    /**
     * Imprime os elementos da árvore usando o caminhamento pré-fixado.
     * Raiz -> Esquerda -> Direita.
     */
    public void imprimePreFixado() {
        System.out.print("Pré-fixado (ArvoreBinariaAlternativa): ");
        imprimePreFixadoRecursivo(this.raiz);
        System.out.println();
    }

    /**
     * Método auxiliar recursivo para o caminhamento pré-fixado.
     * 
     * @param no O nó raiz da subárvore a ser impressa.
     */
    private void imprimePreFixadoRecursivo(NodoArvore<T> no) {
        if (no != null) {
            System.out.print(no.objeto + " ");
            imprimePreFixadoRecursivo(no.filhoEsquerda);
            imprimePreFixadoRecursivo(no.filhoDireita);
        }
    }

    /**
     * Imprime os elementos da árvore usando o caminhamento em ordem.
     * Esquerda -> Raiz -> Direita.
     */
    public void imprimeEmOrdem() {
        System.out.print("Em ordem (ArvoreBinariaAlternativa): ");
        imprimeEmOrdemRecursivo(this.raiz);
        System.out.println();
    }

    /**
     * Método auxiliar recursivo para o caminhamento em ordem.
     * 
     * @param no O nó raiz da subárvore a ser impressa.
     */
    private void imprimeEmOrdemRecursivo(NodoArvore<T> no) {
        if (no != null) {
            imprimeEmOrdemRecursivo(no.filhoEsquerda);
            System.out.print(no.objeto + " ");
            imprimeEmOrdemRecursivo(no.filhoDireita);
        }
    }

    /**
     * Imprime os elementos da árvore usando o caminhamento pós-fixado.
     * Esquerda -> Direita -> Raiz.
     */
    public void imprimePosFixado() {
        System.out.print("Pós-fixado (ArvoreBinariaAlternativa): ");
        imprimePosFixadoRecursivo(this.raiz);
        System.out.println();
    }

    /**
     * Método auxiliar recursivo para o caminhamento pós-fixado.
     * 
     * @param no O nó raiz da subárvore a ser impressa.
     */
    private void imprimePosFixadoRecursivo(NodoArvore<T> no) {
        if (no != null) {
            imprimePosFixadoRecursivo(no.filhoEsquerda);
            imprimePosFixadoRecursivo(no.filhoDireita);
            System.out.print(no.objeto + " ");
        }
    }
}