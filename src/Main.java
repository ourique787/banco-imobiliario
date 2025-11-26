import java.util.Scanner;

public class Main {
    private static Jogo jogo;
    private static Scanner scanner;

    //classe de execução main, chama as funções e executa o programa
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        jogo = new Jogo();

        carregarDadosTeste();
        menuPrincipal();

        scanner.close();
    }

    private static void carregarDadosTeste() {
        String[][] dadosImoveis = {
                {"Casa do Bosque", "200000", "1100"},
                {"Apartamento Central", "350000", "1800"},
                {"Vila das Flores", "400000", "2200"},
                {"Pousada da Praia", "500000", "2700"},
                {"Mansão da Colina", "600000", "3300"},
                {"Residência do Lago", "450000", "2500"},
                {"Cobertura Diamante", "700000", "3700"},
                {"Edifício Horizonte", "550000", "2900"},
                {"Chácara do Sol", "300000", "1600"},
                {"Fazenda Boa Vista", "250000", "1300"}
        };

        for (String[] dados : dadosImoveis) {
            Imovel imovel = new Imovel(
                    dados[0],
                    Double.parseDouble(dados[1]),
                    Double.parseDouble(dados[2])
            );
            jogo.getImoveisDisponiveis().add(imovel);
        }

        System.out.println("✓ 10 imóveis pré-cadastrados para início rápido.");
    }

    private static void menuPrincipal() {
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n" + repetirCaractere('=', 50));
            System.out.println("    SIMULADOR DE JOGO DE TABULEIRO");
            System.out.println(repetirCaractere('=', 50));
            System.out.println("Seja bem-vindo! Antes de começar, vamos configurar a partida.");
            System.out.println("\n--- MENU DE CONFIGURAÇÃO ---");
            System.out.println("1. Gerenciar Jogadores");
            System.out.println("2. Gerenciar Imóveis");
            System.out.println("3. Definir Configurações da Partida");
            System.out.println("4. Iniciar Jogo");
            System.out.println("0. Sair do Programa");
            System.out.print("\n>> Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    menuGerenciarJogadores();
                    break;
                case 2:
                    menuGerenciarImoveis();
                    break;
                case 3:
                    menuConfiguracoes();
                    break;
                case 4:
                    tentarIniciarJogo();
                    break;
                case 0:
                    System.out.println("\n Obrigado por jogar! Até logo!");
                    continuar = false;
                    break;
                default:
                    System.out.println("\n✗ Opção inválida! Tente novamente.");
            }
        }
    }

    private static void menuGerenciarJogadores() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("\n--- MENU DE JOGADORES ---");
            System.out.printf("(Atualmente: %d/6 jogadores cadastrados)\n\n",
                    jogo.getJogadores().size());
            System.out.println("1. Cadastrar Novo Jogador");
            System.out.println("2. Listar Jogadores Cadastrados");
            System.out.println("3. Atualizar Dados de Jogador");
            System.out.println("4. Remover Jogador");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("\n>> Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    jogo.cadastrarJogador();
                    break;
                case 2:
                    jogo.listarJogadores();
                    break;
                case 3:
                    jogo.atualizarJogador();
                    break;
                case 4:
                    jogo.removerJogador();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("\n✗ Opção inválida!");
            }
        }
    }

    private static void menuGerenciarImoveis() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("\n--- MENU DE IMÓVEIS ---");
            System.out.printf("(Atualmente: %d/40 imóveis cadastrados)\n\n",
                    jogo.getImoveisDisponiveis().size());
            System.out.println("1. Cadastrar Novo Imóvel");
            System.out.println("2. Listar Imóveis Cadastrados");
            System.out.println("3. Atualizar Dados de Imóvel");
            System.out.println("4. Remover Imóvel");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("\n>> Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    jogo.cadastrarImovel();
                    break;
                case 2:
                    jogo.listarImoveis();
                    break;
                case 3:
                    jogo.atualizarImovel();
                    break;
                case 4:
                    jogo.removerImovel();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("\n✗ Opção inválida!");
            }
        }
    }

    private static void menuConfiguracoes() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("\n--- CONFIGURAÇÕES DA PARTIDA ---");
            System.out.println("1. Definir Saldo Inicial (Atual: R$ " + jogo.getSaldoInicial() + ")");
            System.out.println("2. Definir Salário por Volta (Atual: R$ " + jogo.getSalarioPorVolta() + ")");
            System.out.println("3. Definir Nº Máximo de Rodadas (Atual: " + jogo.getNumeroMaximoRodadas() + ")");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("\n>> Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    jogo.definirSaldoInicial();
                    break;
                case 2:
                    jogo.definirSalarioPorVolta();
                    break;
                case 3:
                    jogo.definirNumeroRodadas();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("\n✗ Opção inválida!");
            }
        }
    }

    private static void tentarIniciarJogo() {
        System.out.println("\nValidando configurações...");

        if (jogo.validarInicioJogo()) {
            System.out.println("Tudo pronto! Iniciando o jogo...");
            System.out.print("\nPressione Enter para começar...");
            scanner.nextLine();

            jogo.iniciarJogo();

            System.out.println("\n--- O que deseja fazer? ---");
            System.out.println("1. Jogar Novamente");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("\n>> Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                jogo = new Jogo();
                carregarDadosTeste();
            }
        } else {
            System.out.println("\nPressione Enter para voltar ao menu...");
            scanner.nextLine();
        }
    }

    private static String repetirCaractere(char c, int vezes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vezes; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
}