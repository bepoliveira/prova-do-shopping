public class Informatica extends Loja {
    private double seguroEletronicos;

    // Construtor recebendo informações para inicializar todos os atributos
    public Informatica(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataDeFundacao, double seguroEletronicos, int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataDeFundacao, quantidadeProdutos);
        this.seguroEletronicos = seguroEletronicos;
    }

    // Método de acesso para o seguro de eletrônicos
    public double getSeguroEletronicos() {
        return seguroEletronicos;
    }

    public void setSeguroEletronicos(double seguroEletronicos) {
        this.seguroEletronicos = seguroEletronicos;
    }

    // Sobrescrita do método toString para incluir informações específicas da classe Informatica
    @Override
    public String toString() {
        return "Informatica{" +
                super.toString() + // Chama o toString da classe Loja para incluir suas informações
                ", seguroEletronicos=" + seguroEletronicos +
                '}';
    }
}