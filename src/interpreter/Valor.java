package interpreter;

public class Valor implements ExpressaoDesconto {
    private double valor;

    public Valor(double valor) {
        this.valor = valor;
    }

    @Override
    public double interpretar() {
        return valor;
    }

    public double getValor() {
        return valor;
    }
}
