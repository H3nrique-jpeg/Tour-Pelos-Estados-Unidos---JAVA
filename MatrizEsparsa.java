
import java.util.ArrayList;

public class MatrizEsparsa<V> {

    private ArrayList<Vertice<V>> vertices;
    private ListaSimplesDesordenada<ElementoMatriz<V>> elementos;

    public MatrizEsparsa(ArrayList<Vertice<V>> verticesDoGrafo) {
        this.vertices = new ArrayList<Vertice<V>>(verticesDoGrafo);
        this.elementos = new ListaSimplesDesordenada<>();
    }

    public void adicionarVertice(Vertice<V> vertice) throws Exception {
        if (vertice == null)
            throw new Exception("Vertice Ausente!");

        if (this.vertices.contains(vertice))
            throw new Exception("Vertice já cadastrado!");

        this.vertices.add(vertice);
    }

    // Localiza o índice de uma cidade na matriz
    private int localizarIndice(V dado) throws Exception {
        if (dado == null)
            throw new Exception("Dado ausente!");

        for (int i = 0; i < this.vertices.size(); i++) {
            Vertice<V> vertice = this.vertices.get(i);

            if (vertice.getDado() != null &&
                vertice.getDado().equals(dado)) {
                return i;
            }
        }

        throw new Exception("Vértice inexistente!");
    }

    // Retorna a distância entre duas cidades
    public double getDistancia(V origem, V destino) throws Exception {
        int linha = localizarIndice(origem);
        int coluna = localizarIndice(destino);

        for (int i = 0; i < elementos.getQuantidade(); i++) {
            ElementoMatriz<V> elemento = elementos.getPosicao(i);

            if (elemento.getLinha() == linha &&
                elemento.getColuna() == coluna) {
                return elemento.getDistancia();
            }
        }

        return Double.POSITIVE_INFINITY;
    }

    // Remove um vértice e suas conexões
    public void removerVertice(Vertice<V> vertice) throws Exception {
        if (vertice == null)
            throw new Exception("Vertice Ausente!");

        int indiceRemover = localizarIndice(vertice.getDado());

        for (int i = 0; i < elementos.getQuantidade();) {
            ElementoMatriz<V> elemento = elementos.getPosicao(i);

            if (elemento.getLinha() == indiceRemover ||
                elemento.getColuna() == indiceRemover) {

                elementos.removaItemIndicado(i);

            } else {

                if (elemento.getLinha() > indiceRemover) {
                    elemento.setLinha(elemento.getLinha() - 1);
                }

                if (elemento.getColuna() > indiceRemover) {
                    elemento.setColuna(elemento.getColuna() - 1);
                }

                i++;
            }
        }

        this.vertices.remove(indiceRemover);
    }

    // Verifica se uma conexão já existe
    private boolean existeElemento(int linha, int coluna) throws Exception {
        for (int i = 0; i < elementos.getQuantidade(); i++) {
            ElementoMatriz<V> elemento = elementos.getPosicao(i);

            if (elemento.getLinha() == linha &&
                elemento.getColuna() == coluna) {
                return true;
            }
        }

        return false;
    }

    // Adiciona uma conexão à matriz esparsa
    public void adicionarElemento(
        V origem,
        V destino,
        double distancia
    ) throws Exception {

        if (origem == null || destino == null)
            throw new Exception("Origem e destino não podem ser nulos!");

        if (!Double.isFinite(distancia) || distancia < 0)
            throw new Exception("Distância inválida!");

        int linha = localizarIndice(origem);
        int coluna = localizarIndice(destino);

        if (existeElemento(linha, coluna))
            throw new Exception("Conexão já cadastrada!");

        ElementoMatriz<V> novo =
            new ElementoMatriz<>(linha, coluna, distancia);

        this.elementos.guardeUmItemNoFinal(novo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        try {
            for (int i = 0; i < elementos.getQuantidade(); i++) {
                ElementoMatriz<V> elemento = elementos.getPosicao(i);

                sb.append(vertices.get(elemento.getLinha()).getDado())
                  .append(" -> ")
                  .append(vertices.get(elemento.getColuna()).getDado())
                  .append(" = ")
                  .append(elemento.getDistancia())
                  .append("\n");
            }

        } catch (Exception ex) {
            sb.append("Erro: ").append(ex.getMessage());
        }

        return sb.toString();
    }
}
