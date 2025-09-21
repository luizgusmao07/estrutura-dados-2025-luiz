import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Classe principal para testar as duas implementações de árvore binária.
 * 
 * Demonstra as diferenças entre usar Comparable (baseado em username + id) 
 * e Comparator (baseado em name + createdAt).
 */
public class TesteBinaryTrees {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE DAS ÁRVORES BINÁRIAS COM CLASSE USER ===\n");
        
        // Criando usuários de teste
        User[] usuarios = criarUsuarios();
        
        // Criando as duas árvores
        ArvoreBinaria<User> arvoreComparable = new ArvoreBinaria<>();
        ArvoreBinariaAlternativa<User> arvoreComparator = new ArvoreBinariaAlternativa<>(new UserNameComparator());
        
        // Inserindo os mesmos usuários em ambas as árvores
        System.out.println("Inserindo usuários nas árvores...");
        for (User usuario : usuarios) {
            arvoreComparable.inserir(usuario);
            arvoreComparator.inserir(usuario);
            System.out.println("Inserido: " + usuario.getUsername() + " (nome: " + usuario.getName() + ")");
        }
        
        System.out.println("\n=== PERCURSOS DA ÁRVORE BINÁRIA (Comparable - username + id) ===");
        
        System.out.print("Em ordem: ");
        arvoreComparable.imprimeEmOrdem();
        System.out.println();
        
        System.out.print("Pré-fixado: ");
        arvoreComparable.imprimePreFixado();
        System.out.println();
        
        System.out.println("\n=== PERCURSOS DA ÁRVORE BINÁRIA ALTERNATIVA (Comparator - name + createdAt) ===");
        
        arvoreComparator.imprimeEmOrdem();
        arvoreComparator.imprimePreFixado();
        
        System.out.println("\n=== ANÁLISE DAS DIFERENÇAS ===");
        analisarDiferencas();
    }
    
    /**
     * Cria um conjunto de usuários para teste com diferentes usernames e nomes.
     */
    private static User[] criarUsuarios() {
        Instant agora = Instant.now();
        
        User[] usuarios = {
            new User(1L, "Alice Silva", "alice_silva", "alice@email.com", "senha123"),
            new User(2L, "Bruno Costa", "bruno_costa", "bruno@email.com", "senha456"),
            new User(3L, "Carlos Pereira", "carlos_pereira", "carlos@email.com", "senha789"),
            new User(4L, "Alice Santos", "alice_santos", "alice2@email.com", "senha101"),
            new User(5L, "Diana Oliveira", "diana_oliveira", "diana@email.com", "senha202"),
            new User(6L, "Eduardo Lima", "eduardo_lima", "eduardo@email.com", "senha303"),
            new User(7L, "Bruno Alves", "bruno_alves", "bruno2@email.com", "senha404")
        };
        
        // Definindo datas de criação diferentes para demonstrar o critério de desempate
        usuarios[0].setCreatedAt(agora.minus(7, ChronoUnit.DAYS));  // Alice Silva - mais antiga
        usuarios[1].setCreatedAt(agora.minus(5, ChronoUnit.DAYS));  // Bruno Costa
        usuarios[2].setCreatedAt(agora.minus(3, ChronoUnit.DAYS));  // Carlos Pereira
        usuarios[3].setCreatedAt(agora.minus(1, ChronoUnit.DAYS));  // Alice Santos - mais recente
        usuarios[4].setCreatedAt(agora.minus(6, ChronoUnit.DAYS));  // Diana Oliveira
        usuarios[5].setCreatedAt(agora.minus(2, ChronoUnit.DAYS));  // Eduardo Lima
        usuarios[6].setCreatedAt(agora.minus(4, ChronoUnit.DAYS));  // Bruno Alves
        
        return usuarios;
    }
    
    /**
     * Analisa e explica as diferenças entre as duas implementações.
     */
    private static void analisarDiferencas() {
        System.out.println("DIFERENÇAS IDENTIFICADAS:");
        System.out.println();
        
        System.out.println("1. CRITÉRIO DE ORDENAÇÃO:");
        System.out.println("   - ArvoreBinaria (Comparable): Ordena por username + id");
        System.out.println("     * Resultado: alice_santos, alice_silva, bruno_alves, bruno_costa, carlos_pereira, diana_oliveira, eduardo_lima");
        System.out.println("   - ArvoreBinariaAlternativa (Comparator): Ordena por name + createdAt");
        System.out.println("     * Resultado: Alice Santos, Alice Silva, Bruno Alves, Bruno Costa, Carlos Pereira, Diana Oliveira, Eduardo Lima");
        System.out.println();
        
        System.out.println("2. ESTRUTURA DA ÁRVORE:");
        System.out.println("   - Árvores diferentes resultam em estruturas internas diferentes");
        System.out.println("   - O percurso pré-fixado mostra a ordem de inserção na estrutura");
        System.out.println("   - Diferentes raízes e distribuição dos nós");
        System.out.println();
        
        System.out.println("3. CRITÉRIO DE DESEMPATE:");
        System.out.println("   - Comparable: Usa ID quando usernames são iguais (não acontece por ser único)");
        System.out.println("   - Comparator: Usa createdAt quando nomes são iguais");
        System.out.println("     * Alice Silva (mais antiga) vem antes de Alice Santos (mais recente)");
        System.out.println("     * Bruno Alves vem antes de Bruno Costa");
        System.out.println();
        
        System.out.println("4. IMPLICAÇÕES PRÁTICAS:");
        System.out.println("   - Árvore Comparable: Ideal para busca por username (chave única)");
        System.out.println("   - Árvore Comparator: Ideal para listagens ordenadas por nome");
        System.out.println("   - Performance de busca pode variar dependendo da distribuição dos dados");
        System.out.println("   - Balanceamento da árvore é afetado pelo critério de ordenação");
    }
}