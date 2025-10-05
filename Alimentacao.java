public class Alimentacao extends Loja {
    private Data dataAlvara;

    // Construtor recebendo informações para inicializar todos os atributos
    public Alimentacao(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataDeFundacao, Data dataAlvara, int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataDeFundacao, quantidadeProdutos);
        this.dataAlvara = dataAlvara;
    }

    // Método de acesso para a data do alvará
    public Data getDataAlvara() {
        return dataAlvara;
    }

    public void setDataAlvara(Data dataAlvara) {
        this.dataAlvara = dataAlvara;
    }

    // Sobrescrita do método toString para incluir informações específicas da classe Alimentacao
    @Override
    public String toString() {
        return "Alimentacao{" +
                super.toString() + // Chama o toString da classe Loja para incluir suas informações
                ", dataAlvara=" + dataAlvara +
                '}';
    }
}
