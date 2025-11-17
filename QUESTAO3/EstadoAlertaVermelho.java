public class EstadoAlertaVermelho extends EstadoBase {
    public EstadoAlertaVermelho(double t, boolean falha) { super(t, falha); }

    @Override
    public void validarTransicao(UsinaContext ctx) throws Exception {
        if (falhaResfriamento) {
            ctx.setEstado(new EstadoEmergencia());
        }
    }
}