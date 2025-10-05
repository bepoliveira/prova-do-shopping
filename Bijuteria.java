public class Bijuteria extends Loja {
    private double metaVendas;

    // Construtor recebendo informações para inicializar todos os atributos
    public Bijuteria(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataDeFundacao, double metaVendas, int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataDeFundacao, quantidadeProdutos);
        this.metaVendas = metaVendas;
    }

    // Método de acesso para a meta de vendas
    public double getMetaVendas() {
        return metaVendas;
    }

    public void setMetaVendas(double metaVendas) {
        this.metaVendas = metaVendas;
    }

    // Sobrescrita do método toString para incluir informações específicas da classe Bijuteria
    @Override
    public String toString() {
        return "Bijuteria{" +
                super.toString() + // Chama o toString da classe Loja para incluir suas informações
                ", metaVendas=" + metaVendas +
                '}';
    }
}

