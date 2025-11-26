public class CasaRestituicao extends Casa {

    //construtor casa de restituição
    public CasaRestituicao(String nome) {
        super(nome, "Restituição");
    }

    //ação de restituição
    @Override
    public void executarAcao(Jogador jogador, Jogo jogo) {
        System.out.println("\n>>> Você parou em: " + getNome());

        double restituicao = jogo.getSalarioPorVolta() * 0.10;

        System.out.printf("Você recebeu uma restituição de R$ %.2f (10%% do salário)!\n",
                restituicao);

        jogador.adicionarSaldo(restituicao);
        System.out.printf("✓ Novo saldo: R$ %.2f\n", jogador.getSaldo());
    }
}