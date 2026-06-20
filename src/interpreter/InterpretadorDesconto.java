package interpreter;

public class InterpretadorDesconto {
    private ExpressaoDesconto expressaoFinal;

    public InterpretadorDesconto(ExpressaoDesconto expressaoFinal) {
        this.expressaoFinal = expressaoFinal;
    }

    public double interpretar() {
        return expressaoFinal.interpretar();
    }
}
