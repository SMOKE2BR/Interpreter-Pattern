package interpreter;

public class Multiplicacao implements ExpressaoDesconto {
    private double x, y;

    public Multiplicacao(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double interpretar() {
        return x * y;
    }
}
