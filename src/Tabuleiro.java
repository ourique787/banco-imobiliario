public class Tabuleiro {
    private NodoTabuleiro inicio;
    private int tamanho;

    //construtor tabuleiro vazio
    public Tabuleiro() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public void adicionarCasa(Casa casa) {
        NodoTabuleiro novoNodo = new NodoTabuleiro(casa);

        if (inicio == null) {
            inicio = novoNodo;
            novoNodo.setProximo(inicio);
        } else {
            NodoTabuleiro atual = inicio;
            while (atual.getProximo() != inicio) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoNodo);
            novoNodo.setProximo(inicio);
        }
        tamanho++;
    }

    public NodoTabuleiro moverJogador(NodoTabuleiro posicaoAtual, int numeroCasas) {
        NodoTabuleiro novaPosicao = posicaoAtual;

        for (int i = 0; i < numeroCasas; i++) {
            novaPosicao = novaPosicao.getProximo();
        }

        return novaPosicao;
    }

    public boolean passouPeloInicio(NodoTabuleiro posicaoAnterior,
                                    NodoTabuleiro posicaoNova,
                                    int numeroCasas) {
        NodoTabuleiro atual = posicaoAnterior;

        for (int i = 0; i < numeroCasas; i++) {
            atual = atual.getProximo();
            // CORRIGIDO: Detecta se passou OU parou no início (exceto na primeira rodada)
            if (atual == inicio && posicaoAnterior != inicio) {
                return true;
            }
        }

        return false;
    }

    public NodoTabuleiro getInicio() {
        return inicio;
    }

    public int getTamanho() {
        return tamanho;
    }

    public String listarCasas() {
        if (inicio == null) {
            return "Tabuleiro vazio.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== TABULEIRO (").append(tamanho).append(" casas) ===\n");

        NodoTabuleiro atual = inicio;
        int posicao = 0;

        do {
            sb.append(String.format("%d. %s\n", posicao++, atual.getCasa()));
            atual = atual.getProximo();
        } while (atual != inicio);

        return sb.toString();
    }

    public boolean estaVazio() {
        return inicio == null;
    }
}