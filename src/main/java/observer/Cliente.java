package observer;

import java.util.Observable;
import java.util.Observer;

public class Cliente implements Observer {

    private String nome;
    private String ultimaNotificacao;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void assinar(Mercado mercado) {
        mercado.addObserver(this);
    }

    @Override
    public void update(Observable mercado, Object arg1) {
        this.ultimaNotificacao = this.nome + ", promoção lançada no " + mercado.toString();
        // System.out.println(this.ultimaNotificacao);
    }
}
