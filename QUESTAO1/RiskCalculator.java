public class RiskCalculator {
    private RiskStrategy strategy;

    public void setStrategy(RiskStrategy strategy) {
        this.strategy = strategy;
    }

    public String calcular(RiskContext ctx) {
        return strategy.calcularRisco(ctx);
    }
}