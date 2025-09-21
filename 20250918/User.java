import java.time.Instant;
import java.util.Objects;

/**
 * Classe User que implementa Comparable.
 * Critério de comparação: username (principal) + id (desempate)
 */
public class User implements Comparable<User> {
    
    private Long id;
    private Instant createdAt;
    private Instant updatedAt;
    private String name;
    private String username;
    private String email;
    private String password;
    private boolean emailVerified;
    private String verificationToken;
    private Instant verificationTokenExpires;
    private boolean isPrivate;
    private String profileImg;
    private String bannerImg;
    private String bio;

    public User() {
        this.emailVerified = false;
        this.isPrivate = false;
        this.createdAt = Instant.now();
    }

    public User(String name, String username, String email, String password) {
        this();
        this.name = name;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public User(Long id, String name, String username, String email, String password) {
        this(name, username, email, password);
        this.id = id;
    }

    /**
     * Implementação do Comparable.
     * Critério de comparação: username (principal) + id (desempate)
     * Isso garante uma ordenação consistente e única.
     */
    @Override
    public int compareTo(User outro) {
        if (outro == null) {
            return 1;
        }
        
        // Primeiro compara por username
        int usernameComparison = this.username.compareTo(outro.username);
        if (usernameComparison != 0) {
            return usernameComparison;
        }
        
        // Em caso de empate no username (não deveria acontecer por ser único),
        // usa o id como critério de desempate
        if (this.id != null && outro.id != null) {
            return this.id.compareTo(outro.id);
        } else if (this.id != null) {
            return 1;
        } else if (outro.id != null) {
            return -1;
        }
        
        return 0; // São iguais
    }

    @Override
    public String toString() {
        return username + "(" + name + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return Objects.equals(username, user.username) && Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, id);
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public String getVerificationToken() {
        return verificationToken;
    }

    public void setVerificationToken(String verificationToken) {
        this.verificationToken = verificationToken;
    }

    public Instant getVerificationTokenExpires() {
        return verificationTokenExpires;
    }

    public void setVerificationTokenExpires(Instant verificationTokenExpires) {
        this.verificationTokenExpires = verificationTokenExpires;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

    public void setPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }

    public String getProfileImg() {
        return profileImg;
    }

    public void setProfileImg(String profileImg) {
        this.profileImg = profileImg;
    }

    public String getBannerImg() {
        return bannerImg;
    }

    public void setBannerImg(String bannerImg) {
        this.bannerImg = bannerImg;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setVisibility(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
}