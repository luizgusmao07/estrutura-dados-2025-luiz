import java.util.Comparator;

/**
 * Comparator para User baseado em critérios alternativos.
 * Critério de comparação: name (principal) + createdAt (desempate)
 * 
 * Este comparator permite ordenar usuários por nome alfabético,
 * e em caso de nomes iguais, por data de criação (mais antigo primeiro).
 */
public class UserNameComparator implements Comparator<User> {
    
    @Override
    public int compare(User u1, User u2) {
        if (u1 == null && u2 == null) {
            return 0;
        }
        if (u1 == null) {
            return -1;
        }
        if (u2 == null) {
            return 1;
        }
        
        // Primeiro compara por nome
        int nameComparison = u1.getName().compareTo(u2.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }
        
        // Em caso de empate no nome, usa a data de criação como critério de desempate
        if (u1.getCreatedAt() != null && u2.getCreatedAt() != null) {
            return u1.getCreatedAt().compareTo(u2.getCreatedAt());
        } else if (u1.getCreatedAt() != null) {
            return 1;
        } else if (u2.getCreatedAt() != null) {
            return -1;
        }
        
        return 0; // São iguais
    }
}