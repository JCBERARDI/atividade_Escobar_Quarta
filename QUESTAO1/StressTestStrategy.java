public class StressTestStrategy implements RiskStrategy {
    @Override
    public String calcularRisco(RiskContext ctx) {
        return "Executando Stress Testing...";
    }
}