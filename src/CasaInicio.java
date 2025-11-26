public class CasaInicio extends Casa {

    //construtor da casa de inicio
    public CasaInicio() {
        super("Início", "Início");
    }

    //ação relacionada ao inicio, passou por ele, ganhou salário.
    @Override
    public void executarAcao(Jogador jogador, Jogo jogo) {
        System.out.println("\n>>> Você está no INÍCIO!");
    }
}