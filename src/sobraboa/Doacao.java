package sobraboa;

import java.io.Serializable;

public class Doacao implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final int doadorId;
    private final String item;
    private final String quantidade;
    private final String horarioLimite;
    private final String endereco;
    private final String regiao;
    private StatusDoacao status = StatusDoacao.DISPONIVEL;
    private Integer receptorId;

    public Doacao(int id, int doadorId, String item, String quantidade,
                  String horarioLimite, String endereco, String regiao) {
        this.id = id;
        this.doadorId = doadorId;
        this.item = item;
        this.quantidade = quantidade;
        this.horarioLimite = horarioLimite;
        this.endereco = endereco;
        this.regiao = regiao;
    }

   
    public boolean reservar(int receptorId) {
        if (status != StatusDoacao.DISPONIVEL) {
            return false;
        }
        this.status = StatusDoacao.RESERVADA;
        this.receptorId = receptorId;
        return true;
    }


    public boolean confirmarRetirada() {
        if (status != StatusDoacao.RESERVADA) {
            return false;
        }
        this.status = StatusDoacao.RETIRADA;
        return true;
    }

    public int getId() { return id; }
    public int getDoadorId() { return doadorId; }
    public String getItem() { return item; }
    public String getQuantidade() { return quantidade; }
    public String getHorarioLimite() { return horarioLimite; }
    public String getEndereco() { return endereco; }
    public String getRegiao() { return regiao; }
    public StatusDoacao getStatus() { return status; }
    public Integer getReceptorId() { return receptorId; }

    @Override
    public String toString() {
        return String.format("#%d | %s (%s) | retirar até %s | %s - %s | %s",
                id, item, quantidade, horarioLimite, endereco, regiao, status);
    }
}
