import java.util.Arrays;

public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    // Construtor recebendo informações para inicializar o nome, endereço e a quantidade máxima de lojas
    public Shopping(String nome, Endereco endereco, int quantidadeMaximaLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[quantidadeMaximaLojas]; // Instancia o array de lojas com a capacidade especificada
    }

    // Métodos de acesso para os atributos
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Loja[] getLojas() {
        return lojas;
    }

    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }

    // Implementação do método toString para exibir informações sobre o shopping
    @Override
    public String toString() {
        return "Shopping{" +
                "nome='" + nome + '\'' +
                ", endereco=" + endereco +
                ", lojas=" + Arrays.toString(lojas) +
                '}';
    }

    // Método para inserir uma loja no array de lojas do shopping
    public boolean insereLoja(Loja novaLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = novaLoja;
                return true; // Loja inserida com sucesso
            }
        }
        return false; // Não há espaço no array para inserir a loja
    }

    // Método para remover uma loja do array de lojas do shopping
    public boolean removeLoja(String nomeLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equals(nomeLoja)) {
                lojas[i] = null;
                return true; // Loja removida com sucesso
            }
        }
        return false; // Loja não encontrada no array
    }

    // Método para obter a quantidade de lojas de um determinado tipo no shopping
    public int quantidadeLojasPorTipo(String tipoLoja) {
        int contador = 0;
        for (Loja loja : lojas) {
            if (loja != null && loja.getClass().getSimpleName().equals(tipoLoja)) {
                contador++;
            }
        }
        if (contador == 0 && !tipoLoja.equals("Cosmetico") && !tipoLoja.equals("Vestuario") && !tipoLoja.equals("Bijuteria") && !tipoLoja.equals("Alimentacao") && !tipoLoja.equals("Informatica")) {
            return -1; // Se o tipo de loja não corresponde a nenhum dos tipos esperados
        }
        return contador;
    }

    // Método para encontrar a loja de Informatica com o seguro mais caro
    public Informatica lojaSeguroMaisCaro() {
        double maxSeguro = -1;
        Informatica lojaMaisCara = null;

        for (Loja loja : lojas) {
            if (loja instanceof Informatica) {
                Informatica informatica = (Informatica) loja;
                if (informatica.getSeguroEletronicos() > maxSeguro) {
                    maxSeguro = informatica.getSeguroEletronicos();
                    lojaMaisCara = informatica;
                }
            }
        }
        return lojaMaisCara;
    }
}
