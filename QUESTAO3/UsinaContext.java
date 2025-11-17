public class UsinaContext {
    private Estado estado;

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void validar() throws Exception {
        estado.validarTransicao(this);
    }
}