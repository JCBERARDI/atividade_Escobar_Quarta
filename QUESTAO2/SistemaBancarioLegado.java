import java.util.HashMap;

public class SistemaBancarioLegado {
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        parametros.put("status", "APROVADO_LEGADO");
        return parametros;
    }
}