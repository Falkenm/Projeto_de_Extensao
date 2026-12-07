package sobraboa;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Guarda usuários e doações em memória e persiste tudo em um arquivo. */
public class Repositorio implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Doacao> doacoes = new ArrayList<>();
    private int proximoUsuarioId = 1;
    private int proximaDoacaoId = 1;

    // ---------- persistência ----------

    public static Repositorio carregar(Path arquivo) {
        if (Files.exists(arquivo)) {
            try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
                return (Repositorio) in.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Aviso: não foi possível ler os dados salvos. Começando do zero.");
            }
        }
        return new Repositorio();
    }

    public void salvar(Path arquivo) {
        try {
            if (arquivo.getParent() != null) {
                Files.createDirectories(arquivo.getParent());
            }
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(arquivo))) {
                out.writeObject(this);
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    // ---------- usuários ----------

    public Optional<Usuario> cadastrarUsuario(String nome, String email, String senha,
                                              TipoUsuario tipo, String regiao) {
        if (buscarPorEmail(email).isPresent()) {
            return Optional.empty();
        }
        Usuario u = new Usuario(proximoUsuarioId++, nome, email, senha, tipo, regiao);
        usuarios.add(u);
        return Optional.of(u);
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarios.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }

    public Optional<Usuario> login(String email, String senha) {
        return buscarPorEmail(email).filter(u -> u.senhaConfere(senha));
    }

    public Optional<Usuario> buscarUsuario(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst();
    }

    // ---------- doações ----------

    public Doacao publicarDoacao(Usuario doador, String item, String quantidade,
                                 String horarioLimite, String endereco, String regiao) {
        Doacao d = new Doacao(proximaDoacaoId++, doador.getId(), item, quantidade,
                horarioLimite, endereco, regiao);
        doacoes.add(d);
        return d;
    }

    /** Doações disponíveis; se regiao for vazia, retorna todas. */
    public List<Doacao> listarDisponiveis(String regiao) {
        List<Doacao> resultado = new ArrayList<>();
        for (Doacao d : doacoes) {
            boolean regiaoOk = regiao == null || regiao.isBlank()
                    || d.getRegiao().toLowerCase().contains(regiao.trim().toLowerCase());
            if (d.getStatus() == StatusDoacao.DISPONIVEL && regiaoOk) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<Doacao> doacoesDoDoador(int doadorId) {
        return doacoes.stream().filter(d -> d.getDoadorId() == doadorId).toList();
    }

    public List<Doacao> reservasDoReceptor(int receptorId) {
        return doacoes.stream()
                .filter(d -> d.getReceptorId() != null && d.getReceptorId() == receptorId)
                .toList();
    }

    public Optional<Doacao> buscarDoacao(int id) {
        return doacoes.stream().filter(d -> d.getId() == id).findFirst();
    }

    /** Total de doações já retiradas (o "impacto" do sistema). */
    public long totalRetiradas() {
        return doacoes.stream().filter(d -> d.getStatus() == StatusDoacao.RETIRADA).count();
    }
}
