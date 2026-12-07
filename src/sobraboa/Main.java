package sobraboa;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Interface de linha de comando do Sobra Boa. */
public class Main {
    private static final Path ARQUIVO = Path.of("data", "sobraboa.dat");

    private final Scanner in = new Scanner(System.in);
    private final Repositorio repo = Repositorio.carregar(ARQUIVO);
    private Usuario logado;

    public static void main(String[] args) {
        new Main().executar();
    }

    private void executar() {
        System.out.println("=== SOBRA BOA - conectando excedentes de comida a quem precisa ===");
        while (true) {
            if (!in.hasNextLine() && logado == null) {
                break;
            }
            if (logado == null) {
                if (!menuInicial()) {
                    break;
                }
            } else if (logado.getTipo() == TipoUsuario.DOADOR) {
                menuDoador();
            } else {
                menuReceptor();
            }
        }
        System.out.println("Até logo!");
    }

    // ---------- menus ----------

    private boolean menuInicial() {
        System.out.println("\n1) Entrar\n2) Cadastrar\n0) Sair");
        String op = ler("Escolha: ");
        switch (op) {
            case "1" -> entrar();
            case "2" -> cadastrar();
            case "0" -> { return false; }
            default -> System.out.println("Opção inválida.");
        }
        return true;
    }

    private void menuDoador() {
        System.out.println("\n--- Doador: " + logado.getNome() + " ---");
        System.out.println("1) Publicar doação\n2) Minhas doações\n3) Confirmar retirada\n0) Sair da conta");
        switch (ler("Escolha: ")) {
            case "1" -> publicar();
            case "2" -> listar(repo.doacoesDoDoador(logado.getId()), "Você ainda não publicou doações.");
            case "3" -> confirmarRetirada();
            case "0" -> logado = null;
            default -> System.out.println("Opção inválida.");
        }
        repo.salvar(ARQUIVO);
    }

    private void menuReceptor() {
        System.out.println("\n--- Receptor: " + logado.getNome() + " ---");
        System.out.println("1) Ver doações disponíveis\n2) Reservar doação\n3) Minhas reservas\n0) Sair da conta");
        switch (ler("Escolha: ")) {
            case "1" -> {
                String regiao = ler("Filtrar por região (Enter = todas): ");
                listar(repo.listarDisponiveis(regiao), "Nenhuma doação disponível.");
            }
            case "2" -> reservar();
            case "3" -> listar(repo.reservasDoReceptor(logado.getId()), "Você ainda não reservou nada.");
            case "0" -> logado = null;
            default -> System.out.println("Opção inválida.");
        }
        repo.salvar(ARQUIVO);
    }

    // ---------- ações ----------

    private void cadastrar() {
        String nome = ler("Nome: ");
        String email = ler("E-mail: ");
        String senha = ler("Senha: ");
        String regiao = ler("Região/bairro: ");
        System.out.println("Perfil: 1) Doador (comércio)  2) Receptor (ONG ou pessoa)");
        TipoUsuario tipo = ler("Escolha: ").equals("1") ? TipoUsuario.DOADOR : TipoUsuario.RECEPTOR;

        if (nome.isBlank() || email.isBlank() || senha.isBlank()) {
            System.out.println("Nome, e-mail e senha são obrigatórios.");
            return;
        }
        Optional<Usuario> novo = repo.cadastrarUsuario(nome, email, senha, tipo, regiao);
        if (novo.isPresent()) {
            repo.salvar(ARQUIVO);
            System.out.println("Cadastro feito! Agora é só entrar.");
        } else {
            System.out.println("Já existe uma conta com esse e-mail.");
        }
    }

    private void entrar() {
        String email = ler("E-mail: ");
        String senha = ler("Senha: ");
        Optional<Usuario> u = repo.login(email, senha);
        if (u.isPresent()) {
            logado = u.get();
        } else {
            System.out.println("E-mail ou senha incorretos.");
        }
    }

    private void publicar() {
        String item = ler("Item (ex.: pães franceses): ");
        String qtd = ler("Quantidade (ex.: 20 unidades): ");
        String limite = ler("Retirar até (ex.: 19:00): ");
        String endereco = ler("Endereço: ");
        String regiao = ler("Região/bairro [" + logado.getRegiao() + "]: ");
        if (regiao.isBlank()) {
            regiao = logado.getRegiao();
        }
        if (item.isBlank() || qtd.isBlank() || limite.isBlank() || endereco.isBlank()) {
            System.out.println("Todos os campos são obrigatórios.");
            return;
        }
        Doacao d = repo.publicarDoacao(logado, item, qtd, limite, endereco, regiao);
        System.out.println("Doação publicada: " + d);
    }

    private void reservar() {
        Integer id = lerInteiro("Número da doação: ");
        if (id == null) {
            return;
        }
        Optional<Doacao> d = repo.buscarDoacao(id);
        if (d.isEmpty()) {
            System.out.println("Doação não encontrada.");
        } else if (d.get().reservar(logado.getId())) {
            System.out.println("Reservada com sucesso! Retire em: " + d.get().getEndereco()
                    + " até " + d.get().getHorarioLimite());
        } else {
            System.out.println("Essa doação já foi reservada por outra pessoa.");
        }
    }

    private void confirmarRetirada() {
        Integer id = lerInteiro("Número da doação retirada: ");
        if (id == null) {
            return;
        }
        Optional<Doacao> d = repo.buscarDoacao(id);
        if (d.isEmpty() || d.get().getDoadorId() != logado.getId()) {
            System.out.println("Doação não encontrada entre as suas.");
        } else if (d.get().confirmarRetirada()) {
            System.out.println("Retirada confirmada. Total de doações concluídas no sistema: "
                    + repo.totalRetiradas());
        } else {
            System.out.println("Só dá para confirmar doações que estejam reservadas.");
        }
    }

    // ---------- utilitários ----------

    private void listar(List<Doacao> lista, String vazio) {
        if (lista.isEmpty()) {
            System.out.println(vazio);
            return;
        }
        lista.forEach(System.out::println);
    }

    private String ler(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "0";
    }

    private Integer lerInteiro(String prompt) {
        try {
            return Integer.parseInt(ler(prompt));
        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido.");
            return null;
        }
    }
}
