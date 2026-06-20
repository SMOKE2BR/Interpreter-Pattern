package interpreter;

public class Soma implements ExpressaoDesconto {
    private double x, y;

    public Soma(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double interpretar() {
        return x + y;
    }
}
