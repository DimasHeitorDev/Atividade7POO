package poo;

public class Produto {
    protected String nome;
    protected double preco;
    protected int estoque;
    protected String descricao;
    protected String id;

    public Produto(String nome, double preco, String descricao, int estoque, String id) {
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.estoque = estoque;
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }
    public double getPreco() {
        return this.preco;
    }
    public int getEstoque() {
        return this.estoque;
    }
    public String getDescricao() {
        return this.descricao;
    }
    public String getId() {
        return this.id;
    }


    public void adicionarEstoque(int qtd) {
        this.estoque += qtd;
    }
}
