import java.util.Scanner;

public class Menu {

    public static final int novaPartida = 1;
    public static final int carregarPartida = 2;
    public static final int consultarRanking = 3;
    public static final int sair = 4;

    private Partida partidaAtual;
    private Scanner scanner = new Scanner(System.in);

    public Partida getPartidaAtual() {
        return partidaAtual;
    }

    public void exibirMenu() {
        int escolha;
        do {
            System.out.println("\nInforme seu desejo: \n" +
                    "1. nova partida; \n" +
                    "2. carregar partida; \n" +
                    "3. consultar ranking; \n" +
                    "4. sair.");
            escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case novaPartida:
                    System.out.println("Nome do jogador: ");
                    String nome = scanner.nextLine();
                    System.out.println("CLasse: 0 = guerreiro, \n 1 = arqueiro, \n 2 = mago): ");
                    int classe = scanner.nextInt();
                    scanner.nextLine();
                    try {
                        this.partidaAtual = new Partida(nome, classe);
                        System.out.println("Nova partida de " + partidaAtual.getJogador().getNome() + ".");
                    } catch (JogoException e) {
                        System.out.println("erro: " + e.getMessage());
                    }
                    break;

                case carregarPartida:
                    System.out.println("Carregando partida salva");
                    break;

                case consultarRanking:
                    System.out.println("Consulta de ranking: ");
                    break;

                case sair:
                    System.out.println("Fechando ");
                    break;

                default:
                    System.out.println("Escolha inválida: " + escolha);
                    break;
            }
        } while (escolha != sair);
        scanner.close();
    }
}