public abstract class Validador {
    protected Validador proximo;

    public Validador encadear(Validador v) {
        this.proximo = v;
        return v;
    }

    public void validar(Documento doc) {
        if (doc.falhas >= 3) return;

        if (executar(doc)) {
            if (proximo != null) proximo.validar(doc);
        } else {
            doc.falhas++;
            if (doc.falhas < 3 && proximo != null) proximo.validar(doc);
        }
    }

    protected abstract boolean executar(Documento doc);
}