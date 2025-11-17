public class ValueAtRiskStrategy implements RiskStrategy {
    @Override
    public String calcularRisco(RiskContext ctx) {
        return "Calculando Value at Risk...";
    }
}