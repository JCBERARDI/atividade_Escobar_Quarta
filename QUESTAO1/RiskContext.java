import java.util.Map;

public class RiskContext {
    private Map<String, Object> parametros;

    public RiskContext(Map<String, Object> parametros) {
        this.parametros = parametros;
    }

    public Map<String, Object> getParametros() {
        return parametros;
    }
}