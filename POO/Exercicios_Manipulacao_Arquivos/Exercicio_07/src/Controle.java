import java.util.HashMap;

public class Controle {

    private HashMap<Integer, Produto> produtos = null;

    public Controle() {
        produtos = new HashMap<>();
    }

    // Cadastrar produto
    public void cadastrarProduto(Produto produto) throws IllegalArgumentException {
        if (produtos.containsKey(produto.getCodigo())) {
            throw new IllegalArgumentException("Já existe um produto com esse código.");
        }

        produtos.put(produto.getCodigo(), produto);
    }

    // Listar o estoque
    public String listarProdutos() {
        String dados = "";

        for (Produto p : produtos.values()) {
            dados += "Código: " + p.getCodigo() + "\nQuantidade disponível: " + p.getQtdDisponivel()
                    + "\nPreço unitário: " + p.getPrecoUnitario() + "\n";
        }

        return dados;
    }

    // Registra entrada
    public void registrarEntrada(int codigo, int quantidade) {
        Produto p = produtos.get(codigo);

        if (p == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        int qtdAtual = p.getQtdDisponivel();
        p.setQtdDisponivel(qtdAtual + quantidade);

    }

    // Registrar saída
    public void registrarSaida(int codigo, int quantidade) {
        Produto p = produtos.get(codigo);

        if (p == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        if (p.getQtdDisponivel() < quantidade) {
            throw new IllegalArgumentException("Quantidade de saída é maior que o estoque.");
        }

        int quantidadeAtual = p.getQtdDisponivel();
        p.setQtdDisponivel(quantidadeAtual - quantidade);
    }

    // Busca o produto
    public Produto buscarProduto(int codigo) {
        return produtos.get(codigo);
    }

}
