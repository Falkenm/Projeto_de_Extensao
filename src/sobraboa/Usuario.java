package sobraboa;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String nome;
    private final String email;
    private final String senhaHash;
    private final TipoUsuario tipo;
    private final String regiao;

    public Usuario(int id, String nome, String email, String senha, TipoUsuario tipo, String regiao) {
        this.id = id;
        this.nome = nome;
        this.email = email.toLowerCase();
        this.senhaHash = hash(senha);
        this.tipo = tipo;
        this.regiao = regiao;
    }

    public boolean senhaConfere(String senha) {
        return senhaHash.equals(hash(senha));
    }

    private static String hash(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(md.digest(senha.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public TipoUsuario getTipo() { return tipo; }
    public String getRegiao() { return regiao; }
}
