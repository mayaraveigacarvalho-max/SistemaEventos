import java.time.LocalDateTime;

public class Evento {
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;

    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String toFileString() {
        return nome + ";" + endereco + ";" + categoria + ";" + horario + ";" + descricao;
    }

    public static Evento fromFileString(String linha) {
        String[] dados = linha.split(";");
        return new Evento(
            dados[0],
            dados[1],
            dados[2],
            LocalDateTime.parse(dados[3]),
            dados[4]
        );
    }

    @Override
    public String toString() {
        return nome + " | " + categoria + " | " + horario + "\n" + descricao;
    }
}