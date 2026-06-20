package interpreter;

public class Subtracao implements ExpressaoDesconto {
    private double x, y;

    public Subtracao(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double interpretar() {
        return x - y;
    }
}
