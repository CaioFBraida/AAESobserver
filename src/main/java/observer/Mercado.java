package observer;


import java.util.Observable;

public class Mercado extends Observable {

    private Integer id;
    private String nome;
    private String cidade;
    private String bairro;

    public Mercado(Integer id, String nome, String cidade, String bairro) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.bairro = bairro;
    }

    public void lancarPromocao() {
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Mercado{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", bairro='" + bairro + '\'' +
                '}';
    }
}
