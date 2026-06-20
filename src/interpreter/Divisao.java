package interpreter;

public class Divisao implements ExpressaoDesconto {
    private double x, y;

    public Divisao(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double interpretar() {
        if (y == 0) throw new ArithmeticException("Divisão por zero!");
        return x / y;
    }
}
