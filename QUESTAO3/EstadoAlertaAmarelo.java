public class EstadoAlertaAmarelo extends EstadoBase {
    public EstadoAlertaAmarelo(double t) { super(t, false); }

    @Override
    public void validarTransicao(UsinaContext ctx) throws Exception {
        if (temperatura > 400) {
            ctx.setEstado(new EstadoAlertaVermelho(temperatura, false));
        }
    }
}