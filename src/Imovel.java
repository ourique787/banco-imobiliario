public class Imovel {
    private static int contadorId = 1;
    private int id;
    private String nome;
    private double precoCompra;
    private double valorAluguel;
    private Jogador proprietario;


    //construtor de imovel
    public Imovel(String nome, double precoCompra, double valorAluguel) {
        this.id = contadorId++;
        this.nome = nome;
        this.precoCompra = precoCompra;
        this.valorAluguel = valorAluguel;
        this.proprietario = null;
    }

    //funções sobre o imovel, como definir proprietario, preço de compra, aluguel, getters e setters;
    public boolean temProprietario() {
        return proprietario != null;
    }

    public void setProprietario(Jogador jogador) {
        this.proprietario = jogador;
    }

    public void removerProprietario() {
        this.proprietario = null;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoCompra() {
        return precoCompra;
    }

    public void setPrecoCompra(double precoCompra) {
        this.precoCompra = precoCompra;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    @Override
    public String toString() {
        String status = temProprietario() ?
                " (Dono: " + proprietario.getNome() + ")" : " (Disponível)";
        return String.format("%d. %s - Preço: R$ %.2f - Aluguel: R$ %.2f%s",
                id, nome, precoCompra, valorAluguel, status);
    }
}