public class ExpectedShortfallStrategy implements RiskStrategy {
    @Override
    public String calcularRisco(RiskContext ctx) {
        return "Calculando Expected Shortfall com parâmetros: " + ctx.getParametros();
    }
}