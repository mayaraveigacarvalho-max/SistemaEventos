import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaEventos sistema = new SistemaEventos();

        System.out.println("=== Cadastro de Usuário ===");
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        Usuario usuario = new Usuario(nome, email, cidade);

        int opcao;

        do {
            System.out.println("\n1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Confirmar participação");
            System.out.println("4 - Ver meus eventos");
            System.out.println("5 - Cancelar participação");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String enome = sc.nextLine();

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    System.out.print("Data e hora (YYYY-MM-DDTHH:MM): ");
                    LocalDateTime horario = LocalDateTime.parse(sc.nextLine());

                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();

                    sistema.cadastrarEvento(new Evento(enome, endereco, categoria, horario, desc));
                    break;

                case 2:
                    List<Evento> eventos = sistema.listarEventos();
                    for (int i = 0; i < eventos.size(); i++) {
                        System.out.println(i + " - " + eventos.get(i));
                    }
                    break;

                case 3:
                    System.out.print("Escolha o evento pelo número: ");
                    int idx = sc.nextInt();
                    usuario.confirmarEvento(sistema.listarEventos().get(idx));
                    break;

                case 4:
                    for (Evento e : usuario.getEventosConfirmados()) {
                        System.out.println(e);
                    }
                    break;

                case 5:
                    System.out.print("Escolha o evento para cancelar: ");
                    int c = sc.nextInt();
                    usuario.cancelarEvento(usuario.getEventosConfirmados().get(c));
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}