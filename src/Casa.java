public abstract class Casa {
    private String nome;
    private String tipo;

    //construtor com nome e tipo de casa
    public Casa(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    //metodo abstrato pra que cada classe implemente sua ação
    public abstract void executarAcao(Jogador jogador, Jogo jogo);

    //getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return nome + " (" + tipo + ")";
    }
}