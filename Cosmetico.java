public class Cosmetico extends Loja {
    private double taxaComercializacao;

    // Construtor recebendo informações para inicializar todos os atributos
    public Cosmetico(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataDeFundacao, double taxaComercializacao, int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataDeFundacao, quantidadeProdutos);
        this.taxaComercializacao = taxaComercializacao;
    }

    // Método de acesso para a taxa de comercialização
    public double getTaxaComercializacao() {
        return taxaComercializacao;
    }

    public void setTaxaComercializacao(double taxaComercializacao) {
        this.taxaComercializacao = taxaComercializacao;
    }

    // Sobrescrita do método toString para incluir informações específicas da classe Cosmetico
    @Override
    public String toString() {
        return "Cosmetico{" +
                super.toString() + // Chama o toString da classe Loja para incluir suas informações
                ", taxaComercializacao=" + taxaComercializacao +
                '}';
    }
}