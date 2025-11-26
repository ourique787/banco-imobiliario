import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Comparator;

public class Jogo {
    private List<Jogador> jogadores;
    private List<Imovel> imoveisDisponiveis;
    private Tabuleiro tabuleiro;
    private double saldoInicial;
    private double salarioPorVolta;
    private int numeroMaximoRodadas;
    private int rodadaAtual;
    private Random random;
    private Scanner scanner;

    //construtor jogo
    public Jogo() {
        this.jogadores = new ArrayList<Jogador>();
        this.imoveisDisponiveis = new ArrayList<Imovel>();
        this.tabuleiro = new Tabuleiro();
        this.saldoInicial = 500000.0;
        this.salarioPorVolta = 2000.0;
        this.numeroMaximoRodadas = 20;
        this.rodadaAtual = 0;
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }

    //funções jogo
    public void cadastrarImovel() {
        if (imoveisDisponiveis.size() >= 40) {
            System.out.println("\n✗ Limite máximo de imóveis atingido (40).");
            return;
        }

        System.out.println("\n=== CADASTRAR NOVO IMÓVEL ===");
        System.out.print("Nome do imóvel: ");
        String nome = scanner.nextLine();

        System.out.print("Preço de compra: R$ ");
        double preco = scanner.nextDouble();

        System.out.print("Valor do aluguel: R$ ");
        double aluguel = scanner.nextDouble();
        scanner.nextLine();

        Imovel imovel = new Imovel(nome, preco, aluguel);
        imoveisDisponiveis.add(imovel);

        System.out.println("\n✓ Imóvel cadastrado com sucesso!");
    }

    public void listarImoveis() {
        System.out.println("\n=== IMÓVEIS CADASTRADOS ===");
        System.out.printf("Total: %d/40 imóveis\n\n", imoveisDisponiveis.size());

        if (imoveisDisponiveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
        } else {
            for (Imovel imovel : imoveisDisponiveis) {
                System.out.println(imovel);
            }
        }
    }

    public void atualizarImovel() {
        listarImoveis();

        if (imoveisDisponiveis.isEmpty()) return;

        System.out.print("\nDigite o ID do imóvel a atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Imovel imovel = buscarImovelPorId(id);
        if (imovel == null) {
            System.out.println("\n✗ Imóvel não encontrado.");
            return;
        }

        System.out.println("\nDeixe em branco para manter o valor atual.");

        System.out.print("Novo nome [" + imovel.getNome() + "]: ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) imovel.setNome(nome);

        System.out.print("Novo preço [R$ " + imovel.getPrecoCompra() + "]: R$ ");
        String precoStr = scanner.nextLine();
        if (!precoStr.isEmpty()) imovel.setPrecoCompra(Double.parseDouble(precoStr));

        System.out.print("Novo aluguel [R$ " + imovel.getValorAluguel() + "]: R$ ");
        String aluguelStr = scanner.nextLine();
        if (!aluguelStr.isEmpty()) imovel.setValorAluguel(Double.parseDouble(aluguelStr));

        System.out.println("\n✓ Imóvel atualizado com sucesso!");
    }

    public void removerImovel() {
        listarImoveis();

        if (imoveisDisponiveis.isEmpty()) return;

        System.out.print("\nDigite o ID do imóvel a remover: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Imovel imovel = buscarImovelPorId(id);
        if (imovel == null) {
            System.out.println("\n✗ Imóvel não encontrado.");
            return;
        }

        imoveisDisponiveis.remove(imovel);
        System.out.println("\n✓ Imóvel removido com sucesso!");
    }

    private Imovel buscarImovelPorId(int id) {
        for (Imovel imovel : imoveisDisponiveis) {
            if (imovel.getId() == id) {
                return imovel;
            }
        }
        return null;
    }

    public void cadastrarJogador() {
        if (jogadores.size() >= 6) {
            System.out.println("\n✗ Limite máximo de jogadores atingido (6).");
            return;
        }

        System.out.println("\n=== CADASTRAR NOVO JOGADOR ===");
        System.out.print("Nome do jogador: ");
        String nome = scanner.nextLine();

        Jogador jogador = new Jogador(nome, saldoInicial);
        jogadores.add(jogador);

        System.out.println("\n✓ Jogador cadastrado com sucesso!");
        System.out.printf("Saldo inicial: R$ %.2f\n", saldoInicial);
    }

    public void listarJogadores() {
        System.out.println("\n=== JOGADORES CADASTRADOS ===");
        System.out.printf("Total: %d/6 jogadores\n\n", jogadores.size());

        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
        } else {
            for (Jogador jogador : jogadores) {
                System.out.println(jogador);
            }
        }
    }

    public void atualizarJogador() {
        listarJogadores();

        if (jogadores.isEmpty()) return;

        System.out.print("\nDigite o ID do jogador a atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Jogador jogador = buscarJogadorPorId(id);
        if (jogador == null) {
            System.out.println("\n✗ Jogador não encontrado.");
            return;
        }

        System.out.print("Novo nome [" + jogador.getNome() + "]: ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) jogador.setNome(nome);

        System.out.println("\n✓ Jogador atualizado com sucesso!");
    }

    public void removerJogador() {
        listarJogadores();

        if (jogadores.isEmpty()) return;

        System.out.print("\nDigite o ID do jogador a remover: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Jogador jogador = buscarJogadorPorId(id);
        if (jogador == null) {
            System.out.println("\n✗ Jogador não encontrado.");
            return;
        }

        jogadores.remove(jogador);
        System.out.println("\n✓ Jogador removido com sucesso!");
    }

    private Jogador buscarJogadorPorId(int id) {
        for (Jogador jogador : jogadores) {
            if (jogador.getId() == id) {
                return jogador;
            }
        }
        return null;
    }

    public void definirSaldoInicial() {
        System.out.printf("\nSaldo inicial atual: R$ %.2f\n", saldoInicial);
        System.out.print("Novo saldo inicial: R$ ");
        saldoInicial = scanner.nextDouble();
        scanner.nextLine();

        for (Jogador jogador : jogadores) {
            jogador.setSaldo(saldoInicial);
        }

        System.out.printf("\n✓ Saldo inicial definido para R$ %.2f\n", saldoInicial);
        if (!jogadores.isEmpty()) {
            System.out.println("✓ Saldo de todos os jogadores atualizados!");
        }
    }

    public void definirSalarioPorVolta() {
        System.out.printf("\nSalário por volta atual: R$ %.2f\n", salarioPorVolta);
        System.out.print("Novo salário por volta: R$ ");
        salarioPorVolta = scanner.nextDouble();
        scanner.nextLine();
        System.out.printf("\n✓ Salário por volta definido para R$ %.2f\n", salarioPorVolta);
    }

    public void definirNumeroRodadas() {
        System.out.printf("\nNúmero máximo de rodadas atual: %d\n", numeroMaximoRodadas);
        System.out.print("Novo número máximo de rodadas: ");
        numeroMaximoRodadas = scanner.nextInt();
        scanner.nextLine();
        System.out.printf("\n✓ Número máximo de rodadas definido para %d\n", numeroMaximoRodadas);
    }

    public boolean validarInicioJogo() {
        if (jogadores.size() < 2) {
            System.out.println("\n✗ ERRO: Mínimo de 2 jogadores não alcançado.");
            System.out.printf("   Jogadores cadastrados: %d\n", jogadores.size());
            return false;
        }

        if (imoveisDisponiveis.size() < 10) {
            System.out.println("\n✗ ERRO: Mínimo de 10 imóveis não alcançado.");
            System.out.printf("   Imóveis cadastrados: %d\n", imoveisDisponiveis.size());
            return false;
        }

        return true;
    }

    public boolean perguntarCompraPorMenu(Jogador jogador, Imovel imovel) {
        System.out.println("\n--- O que deseja fazer? ---");
        System.out.println("1. Comprar Imóvel");
        System.out.println("2. Passar a vez");
        System.out.print(">> Escolha uma opção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        return opcao == 1;
    }

    public void inicializarTabuleiro() {
        tabuleiro.adicionarCasa(new CasaInicio());

        for (Imovel imovel : imoveisDisponiveis) {
            tabuleiro.adicionarCasa(new CasaImovel(imovel));
        }

        int totalCasas = imoveisDisponiveis.size();
        int[] posicoesImposto = {totalCasas / 4, totalCasas / 2, 3 * totalCasas / 4};

        for (int pos : posicoesImposto) {
            if (pos > 0 && pos < totalCasas) {
                tabuleiro.adicionarCasa(new CasaImposto("Imposto"));
            }
        }

        tabuleiro.adicionarCasa(new CasaRestituicao("Restituição de IR"));
        tabuleiro.adicionarCasa(new CasaRestituicao("Bônus do Governo"));

        System.out.println("\n✓ Tabuleiro criado com " + tabuleiro.getTamanho() + " casas!");
    }

    public void posicionarJogadores() {
        NodoTabuleiro inicio = tabuleiro.getInicio();
        for (Jogador jogador : jogadores) {
            jogador.setPosicaoAtual(inicio);
        }
    }

    public void iniciarJogo() {
        System.out.println("\n" + repetirCaractere('=', 50));
        System.out.println("        INICIANDO O JOGO!");
        System.out.println(repetirCaractere('=', 50));

        inicializarTabuleiro();
        posicionarJogadores();
        executarRodadas();
        encerrarJogo();
    }

    private void executarRodadas() {
        rodadaAtual = 1;

        while (rodadaAtual <= numeroMaximoRodadas) {
            System.out.println("\n" + repetirCaractere('=', 50));
            System.out.printf("    RODADA %d de %d\n", rodadaAtual, numeroMaximoRodadas);
            System.out.println(repetirCaractere('=', 50));

            for (Jogador jogador : jogadores) {
                if (!jogador.isFalido()) {
                    executarTurno(jogador);

                    System.out.print("\nPressione Enter para continuar...");
                    scanner.nextLine();
                }
            }

            if (contarJogadoresAtivos() <= 1) {
                System.out.println("\n⚠ Apenas um jogador restante! Encerrando o jogo...");
                break;
            }

            rodadaAtual++;
        }
    }

    private void executarTurno(Jogador jogador) {
        System.out.println("\n" + repetirCaractere('-', 50));
        System.out.printf("    VEZ DE: %s\n", jogador.getNome().toUpperCase());
        System.out.println(repetirCaractere('-', 50));
        System.out.printf("Posição atual: %s\n", jogador.getPosicaoAtual().getCasa().getNome());
        System.out.printf("Saldo: R$ %.2f\n", jogador.getSaldo());

        boolean continuarTurno = true;
        while (continuarTurno) {
            System.out.println("\n--- O que você deseja fazer? ---");
            System.out.println("1. Lançar Dados e Mover");
            System.out.println("2. Ver Meu Status Completo");
            System.out.println("0. Desistir do Jogo");
            System.out.print(">> Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    moverJogador(jogador);
                    continuarTurno = false;
                    break;
                case 2:
                    System.out.println("\n" + jogador.getStatusCompleto());
                    break;
                case 0:
                    System.out.println("\n→ Você desistiu do jogo.");
                    jogador.declararFalencia();
                    continuarTurno = false;
                    break;
                default:
                    System.out.println("\n✗ Opção inválida!");
            }
        }
    }

    private void moverJogador(Jogador jogador) {
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int soma = dado1 + dado2;

        System.out.printf("\n🎲 Você tirou: %d e %d. Total: %d\n", dado1, dado2, soma);
        System.out.println("Avançando " + soma + " casas...");

        NodoTabuleiro posicaoAnterior = jogador.getPosicaoAtual();
        NodoTabuleiro novaPosicao = tabuleiro.moverJogador(posicaoAnterior, soma);
        jogador.setPosicaoAtual(novaPosicao);

        if (tabuleiro.passouPeloInicio(posicaoAnterior, novaPosicao, soma)) {
            System.out.printf("\n💰 Você completou uma volta! Recebeu R$ %.2f de salário!\n",
                    salarioPorVolta);
            jogador.adicionarSaldo(salarioPorVolta);
        }

        if (!jogador.isFalido()) {
            novaPosicao.getCasa().executarAcao(jogador, this);
        }
    }

    private int contarJogadoresAtivos() {
        int ativos = 0;
        for (Jogador jogador : jogadores) {
            if (!jogador.isFalido()) {
                ativos++;
            }
        }
        return ativos;
    }

    private void encerrarJogo() {
        System.out.println("\n" + repetirCaractere('=', 50));
        System.out.println("           FIM DE JOGO!");
        System.out.println(repetirCaractere('=', 50));

        if (rodadaAtual > numeroMaximoRodadas) {
            System.out.println("\nMotivo: Número máximo de rodadas atingido.");
        } else {
            System.out.println("\nMotivo: Apenas um jogador restante.");
        }

        Jogador vencedor = null;
        double maiorPatrimonio = -1;

        System.out.println("\n--- RANKING FINAL ---");

        jogadores.sort(new Comparator<Jogador>() {
            public int compare(Jogador j1, Jogador j2) {
                return Double.compare(j2.calcularPatrimonio(), j1.calcularPatrimonio());
            }
        });

        int posicao = 1;
        for (Jogador jogador : jogadores) {
            double patrimonio = jogador.calcularPatrimonio();
            String status = jogador.isFalido() ? " (FALIDO)" : "";

            if (patrimonio > maiorPatrimonio && !jogador.isFalido()) {
                maiorPatrimonio = patrimonio;
                vencedor = jogador;
            }

            if (posicao == 1 && !jogador.isFalido()) {
                System.out.printf("%d. 🏆 VENCEDOR: %s - Patrimônio: R$ %.2f%s\n",
                        posicao, jogador.getNome(), patrimonio, status);
            } else {
                System.out.printf("%d. %s - Patrimônio: R$ %.2f%s\n",
                        posicao, jogador.getNome(), patrimonio, status);
            }
            posicao++;
        }

        if (vencedor != null) {
            System.out.println("\n🎉 Parabéns, " + vencedor.getNome() + "! Você venceu o jogo!");
        }
    }

    private String repetirCaractere(char c, int vezes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vezes; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    public double getSalarioPorVolta() {
        return salarioPorVolta;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public int getNumeroMaximoRodadas() {
        return numeroMaximoRodadas;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public List<Imovel> getImoveisDisponiveis() {
        return imoveisDisponiveis;
    }

    public Scanner getScanner() {
        return scanner;
    }
}