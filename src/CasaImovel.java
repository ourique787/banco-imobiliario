public class CasaImovel extends Casa {
    private Imovel imovel;

    //construtor pra criar uma casa de Imovel
    public CasaImovel(Imovel imovel) {
        super(imovel.getNome(), "Imóvel");
        this.imovel = imovel;
    }

    //ação relacionada aos imóveis
    @Override
    public void executarAcao(Jogador jogador, Jogo jogo) {
        System.out.println("\n>>> Você parou em: " + imovel.getNome());

        if (!imovel.temProprietario()) {
            System.out.println("Este imóvel está DISPONÍVEL para compra!");
            System.out.printf("Preço: R$ %.2f | Aluguel: R$ %.2f\n",
                    imovel.getPrecoCompra(), imovel.getValorAluguel());
            System.out.printf("Seu saldo atual: R$ %.2f\n", jogador.getSaldo());

            if (jogo.perguntarCompraPorMenu(jogador, imovel)) {
                if (jogador.getSaldo() >= imovel.getPrecoCompra()) {
                    jogador.removerSaldo(imovel.getPrecoCompra());
                    jogador.adicionarPropriedade(imovel);
                    System.out.printf("\n✓ Parabéns! Você comprou '%s' por R$ %.2f!\n",
                            imovel.getNome(), imovel.getPrecoCompra());
                    System.out.printf("Novo saldo: R$ %.2f\n", jogador.getSaldo());
                } else {
                    System.out.println("\n✗ Saldo insuficiente para comprar este imóvel.");
                }
            } else {
                System.out.println("\n→ Você optou por não comprar o imóvel.");
            }
        }
        else if (imovel.getProprietario() != jogador) {
            Jogador proprietario = imovel.getProprietario();
            double aluguel = imovel.getValorAluguel();

            System.out.printf("Este imóvel pertence a %s.\n", proprietario.getNome());
            System.out.printf("Você deve pagar R$ %.2f de aluguel.\n", aluguel);

            if (jogador.removerSaldo(aluguel)) {
                proprietario.adicionarSaldo(aluguel);
                System.out.printf("\n✓ Você pagou R$ %.2f de aluguel para %s.\n",
                        aluguel, proprietario.getNome());
                System.out.printf("Seu novo saldo: R$ %.2f\n", jogador.getSaldo());
            } else {
                System.out.println("\n✗ Você não tem saldo suficiente para pagar o aluguel!");
                System.out.println("Você foi declarado FALIDO!");
                jogador.declararFalencia();
            }
        }
        else {
            System.out.println("Este imóvel é SEU! Nenhuma ação necessária.");
        }
    }

    public Imovel getImovel() {
        return imovel;
    }
}