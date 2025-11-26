import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private static int contadorId = 1;
    private int id;
    private String nome;
    private double saldo;
    private NodoTabuleiro posicaoAtual;
    private List<Imovel> propriedades;
    private boolean falido;

    //construtor do jogador
    public Jogador(String nome, double saldoInicial) {
        this.id = contadorId++;
        this.nome = nome;
        this.saldo = saldoInicial;
        this.propriedades = new ArrayList<Imovel>();
        this.falido = false;
    }

    //funções do jogador necessarias para o jogo, adicionar/remover saldo, calculo, falencia e getters/setters
    public void adicionarSaldo(double valor) {
        this.saldo += valor;
    }

    public boolean removerSaldo(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void adicionarPropriedade(Imovel imovel) {
        propriedades.add(imovel);
        imovel.setProprietario(this);
    }

    public void removerPropriedade(Imovel imovel) {
        propriedades.remove(imovel);
        imovel.removerProprietario();
    }

    public double calcularPatrimonio() {
        double valorImoveis = 0;
        for (Imovel imovel : propriedades) {
            valorImoveis += imovel.getPrecoCompra();
        }
        return saldo + valorImoveis;
    }

    public boolean possuiImovel(Imovel imovel) {
        return propriedades.contains(imovel);
    }

    public void declararFalencia() {
        this.falido = true;
        for (Imovel imovel : propriedades) {
            imovel.removerProprietario();
        }
        propriedades.clear();
        this.saldo = 0;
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

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public NodoTabuleiro getPosicaoAtual() {
        return posicaoAtual;
    }

    public void setPosicaoAtual(NodoTabuleiro posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public List<Imovel> getPropriedades() {
        return propriedades;
    }

    public boolean isFalido() {
        return falido;
    }

    @Override
    public String toString() {
        String status = falido ? " (FALIDO)" : "";
        return String.format("ID: %d | %s - Saldo: R$ %.2f - Propriedades: %d%s",
                id, nome, saldo, propriedades.size(), status);
    }

    public String getStatusCompleto() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== STATUS DE ").append(nome.toUpperCase()).append(" ===\n");
        sb.append(String.format("Saldo: R$ %.2f\n", saldo));
        sb.append(String.format("Patrimônio Total: R$ %.2f\n", calcularPatrimonio()));
        sb.append(String.format("Número de Propriedades: %d\n", propriedades.size()));

        if (!propriedades.isEmpty()) {
            sb.append("\n--- Propriedades ---\n");
            for (Imovel imovel : propriedades) {
                sb.append(String.format("- %s (R$ %.2f)\n",
                        imovel.getNome(), imovel.getPrecoCompra()));
            }
        }

        if (falido) {
            sb.append("\nSTATUS: FALIDO\n");
        }

        return sb.toString();
    }
}