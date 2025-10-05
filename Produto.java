public class Produto {
    private String nome;
    private double preco;
    private Data dataValidade; // Novo atributo para a data de validade

    // Construtor recebendo todos os atributos, incluindo a Data de Validade
    public Produto(String nome, double preco, Data dataValidade) {
        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataValidade;
    }

    // Métodos de acesso (getters e setters)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Data getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(Data dataValidade) {
        this.dataValidade = dataValidade;
    }

    // Método toString
    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                '}';
    }

    public boolean estaVencido(Data dataAtual) {
        // Verifica se a data atual é posterior à data de validade do produto
        if (dataAtual.getAno() > this.dataValidade.getAno() ||
                (dataAtual.getAno() == this.dataValidade.getAno() &&
                        dataAtual.getMes() > this.dataValidade.getMes()) ||
                (dataAtual.getAno() == this.dataValidade.getAno() &&
                        dataAtual.getMes() == this.dataValidade.getMes() &&
                        dataAtual.getDia() > this.dataValidade.getDia())) {
            return true; // Produto está vencido
        } else {
            return false; // Produto não está vencido
        }
    }
}
