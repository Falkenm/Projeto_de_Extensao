package sobraboa;

/** Perfis possíveis no sistema. */
public enum TipoUsuario {
    DOADOR("Doador (comércio)"),
    RECEPTOR("Receptor (ONG ou pessoa)");

    private final String descricao;

    TipoUsuario(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
