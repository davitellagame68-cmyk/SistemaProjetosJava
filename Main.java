import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Usuario gerente = new Usuario(
            "Carlos Silva",
            "12345678900",
            "carlos@email.com",
            "Gerente de Projetos",
            "carlos123",
            "123456",
            "gerente"
        );

        Usuario admin = new Usuario(
            "Fernanda Rocha",
            "33333333333",
            "fernanda@email.com",
            "Administradora",
            "fernanda123",
            "123",
            "administrador"
        );

        Usuario colab1 = new Usuario(
            "Ana Souza",
            "11111111111",
            "ana@email.com",
            "Desenvolvedora",
            "ana123",
            "123",
            "colaborador"
        );

        Usuario[] equipe = {colab1, admin};

        Projeto projeto = new Projeto(
            "Controle de ciclos de máquinas",
            "PCP para monitorar ciclos de máquinas em tempo real",
            "01/04/2026",
            "30/09/2026",
            "em andamento",
            gerente,
            equipe
        );

        int op;

        do {
            System.out.println("\n1 - Mostrar Projeto");
            System.out.println("2 - Mostrar Gerente");
            System.out.println("3 - Mostrar Colaboradores");
            System.out.println("4 - Mostrar Descrição");
            System.out.println("5 - Mostrar Status");
            System.out.println("6 - Mostrar Datas");
            System.out.println("7 - Mostrar Tudo");
            System.out.println("8 - Mostrar Administrador");
            System.out.println("9 - Alterar Status");
            System.out.println("0 - Sair");
            op = sc.nextInt();

            switch(op) {

                case 1:
                    System.out.println("Projeto: " + projeto.getNome());
                    break;

                case 2:
                    System.out.println("Gerente: " + projeto.getGerente().getNomeCompleto());
                    break;

                case 3:
                    System.out.println("Colaboradores:");
                    for (Usuario u : projeto.getColaboradores()) {
                        System.out.println("- " + u.getNomeCompleto());
                    }
                    break;

                case 4:
                    System.out.println("Descrição: " + projeto.getDescricao());
                    break;

                case 5:
                    System.out.println("Status: " + projeto.getStatus());
                    break;

                case 6:
                    System.out.println("Data início: " + projeto.getDataInicio());
                    System.out.println("Data fim: " + projeto.getDataFim());
                    break;

                case 7:
                    System.out.println("Projeto: " + projeto.getNome());
                    System.out.println("Descrição: " + projeto.getDescricao());
                    System.out.println("Status: " + projeto.getStatus());
                    System.out.println("Gerente: " + projeto.getGerente().getNomeCompleto());

                    System.out.println("Colaboradores:");
                    for (Usuario u : projeto.getColaboradores()) {
                        System.out.println("- " + u.getNomeCompleto());
                    }
                    break;
                    case 8:
    System.out.println("Administrador:");
    for (Usuario u : projeto.getColaboradores()) {
        if (u.getPerfil().equals("administrador")) {
            System.out.println(u.getNomeCompleto());
        }
    }
    break;
              case 9:
    System.out.println("Escolha o status:");
    System.out.println("1 - Planejado");
    System.out.println("2 - Em andamento");
    System.out.println("3 - Concluido");
    System.out.println("4 - Cancelado");

    int escolha = sc.nextInt();

    switch(escolha) {
        case 1:
            projeto.setStatus("planejado");
            break;
        case 2:
            projeto.setStatus("em andamento");
            break;
        case 3:
            projeto.setStatus("concluido");
            break;
        case 4:
            projeto.setStatus("cancelado");
            break;
        default:
            System.out.println("Opção inválida");
    }
    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (op != 0);
    }
    
}