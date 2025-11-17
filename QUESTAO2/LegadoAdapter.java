import java.util.HashMap;

public class LegadoAdapter implements ProcessadorTransacoes {
    private SistemaBancarioLegado legado = new SistemaBancarioLegado();

    @Override
    public String autorizar(String cartao, double valor, String moeda) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("numero_cartao", cartao);
        map.put("valor", valor);
        map.put("moeda", traduzirMoeda(moeda));
        map.put("origem", "MODERNO");

        HashMap<String, Object> resp = legado.processarTransacao(map);
        return "Status legado: " + resp.get("status");
    }

    private int traduzirMoeda(String moeda) {
        switch (moeda) {
            case "USD": return 1;
            case "EUR": return 2;
            default: return 3;
        }
    }
}