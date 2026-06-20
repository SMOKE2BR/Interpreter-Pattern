package interpreter;

public class Main {
    static void main(String[] args) {
        Produto produto = new Produto("Notebook", 3000.0);

        double desconto = 10.0; // 10%
        double precoFinal = produto.calcularPrecoComDesconto(desconto);

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço original: R$" + produto.getPreco());
        System.out.println("Preço com desconto de " + desconto + "%: R$" + precoFinal);

        // Exemplo de uso do interpretador com operações
        ExpressaoDesconto soma = new Soma(5, 3);
        ExpressaoDesconto sub = new Subtracao(10, 4);
        ExpressaoDesconto mult = new Multiplicacao(2, 6);
        ExpressaoDesconto div = new Divisao(20, 5);

        System.out.println("Soma: " + soma.interpretar());
        System.out.println("Subtração: " + sub.interpretar());
        System.out.println("Multiplicação: " + mult.interpretar());
        System.out.println("Divisão: " + div.interpretar());
    }
}
