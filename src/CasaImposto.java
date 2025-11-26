public class CasaImposto extends Casa {

    //construtor de uma casa de imposto
    public CasaImposto(String nome) {
        super(nome, "Imposto");
    }

    //ação relacionada a imposto
    @Override
    public void executarAcao(Jogador jogador, Jogo jogo) {
        System.out.println("\n>>> Você parou em: " + getNome());

        double patrimonio = jogador.calcularPatrimonio();
        double imposto = patrimonio * 0.05;

        System.out.printf("Seu patrimônio total: R$ %.2f\n", patrimonio);
        System.out.printf("Você deve pagar 5%% de imposto: R$ %.2f\n", imposto);

        if (jogador.removerSaldo(imposto)) {
            System.out.printf("\n✓ Imposto pago! Novo saldo: R$ %.2f\n", jogador.getSaldo());
        } else {
            System.out.println("\n✗ Você não tem saldo suficiente para pagar o imposto!");
            System.out.println("Você foi declarado FALIDO!");
            jogador.declararFalencia();
        }
    }
}