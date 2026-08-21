package domain;
import java.util.List;
public class Area {
    private Integer id;
    private String nome;
    private List<AreaDaAtividade> atividadeOfertadas;
    public Area(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public List<AreaDaAtividade> getAtividadeOfertadas() {
        return atividadeOfertadas;
    }
    public void setAtividadeOfertadas(List<AreaDaAtividade> atividadeOfertadas) {
        this.atividadeOfertadas = atividadeOfertadas;
    }
    @Override
    public String toString() {
        return "Area [id=" + id + ", nome=" + nome + "]";
    }
}