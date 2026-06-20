package interpreter;

public class Produto {
    private String nome;
    private double preco;
    public static final String formula = "preco - preco * desconto / 100.0";

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double calcularPrecoComDesconto(double desconto) {
        return preco - preco * desconto / 100.0;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}
