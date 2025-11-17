public class EstadoOperacaoNormal extends EstadoBase {
    public EstadoOperacaoNormal(double t) { super(t, false); }

    @Override
    public void validarTransicao(UsinaContext ctx) throws Exception {
        if (temperatura > 300) {
            ctx.setEstado(new EstadoAlertaAmarelo(temperatura));
        }
    }
}