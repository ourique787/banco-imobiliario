//no da lista circular

public class NodoTabuleiro {
    private Casa casa;
    private NodoTabuleiro proximo;

    public NodoTabuleiro(Casa casa) {
        this.casa = casa;
        this.proximo = null;
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa casa) {
        this.casa = casa;
    }

    public NodoTabuleiro getProximo() {
        return proximo;
    }

    public void setProximo(NodoTabuleiro proximo) {
        this.proximo = proximo;
    }
}