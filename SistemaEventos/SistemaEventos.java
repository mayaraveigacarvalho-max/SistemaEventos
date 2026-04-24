import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class SistemaEventos {
    private List<Evento> eventos;
    private final String FILE_NAME = "events.data";

    public SistemaEventos() {
        eventos = new ArrayList<>();
        carregarArquivo();
    }

    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
        salvarArquivo();
    }

    public List<Evento> listarEventos() {
        eventos.sort(Comparator.comparing(Evento::getHorario));
        return eventos;
    }

    public List<Evento> eventosFuturos() {
        List<Evento> futuros = new ArrayList<>();
        for (Evento e : eventos) {
            if (e.getHorario().isAfter(LocalDateTime.now())) {
                futuros.add(e);
            }
        }
        return futuros;
    }

    public List<Evento> eventosPassados() {
        List<Evento> passados = new ArrayList<>();
        for (Evento e : eventos) {
            if (e.getHorario().isBefore(LocalDateTime.now())) {
                passados.add(e);
            }
        }
        return passados;
    }

    private void salvarArquivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Evento e : eventos) {
                bw.write(e.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo");
        }
    }

    private void carregarArquivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                eventos.add(Evento.fromFileString(linha));
            }
        } catch (IOException e) {
            System.out.println("Arquivo não encontrado, criando novo...");
        }
    }
}