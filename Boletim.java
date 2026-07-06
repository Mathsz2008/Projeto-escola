import java.util.ArrayList;
import java.util.List;

public class Boletim {

    private List<Avaliacao> avaliacoes = new ArrayList<>();

    public List<Avaliacao> getAvaliacoes() {
        return this.avaliacoes;
    }

    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        this.avaliacoes.add(avaliacao);
    }

    public double calcularMedia() {

        if (avaliacoes.size() == 0) {
            return 0;
        }

        double soma = 0;

        for (Avaliacao avaliacao : avaliacoes) {
            soma += avaliacao.getNota();
        }

        return soma / avaliacoes.size();
    }

}