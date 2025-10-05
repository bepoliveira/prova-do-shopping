public class Vestuario extends Loja {
    private boolean produtosImportados;

    // Construtor recebendo informações para inicializar todos os atributos
    public Vestuario(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataDeFundacao, boolean produtosImportados, int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataDeFundacao, quantidadeProdutos);
        this.produtosImportados = produtosImportados;
    }

    // Método de acesso para produtos importados
    public boolean getProdutosImportados() {
        return produtosImportados;
    }

    public void setProdutosImportados(boolean produtosImportados) {
        this.produtosImportados = produtosImportados;
    }

    // Sobrescrita do método toString para incluir informações específicas da classe Vestuario
    @Override
    public String toString() {
        return "Vestuario{" +
                super.toString() + // Chama o toString da classe Loja para incluir suas informações
                ", produtosImportados=" + produtosImportados +
                '}';
    }
}
