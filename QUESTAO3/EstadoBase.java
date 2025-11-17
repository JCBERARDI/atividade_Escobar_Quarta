public abstract class EstadoBase implements Estado {
    protected double temperatura;
    protected boolean falhaResfriamento;

    public EstadoBase(double temperatura, boolean falhaResfriamento) {
        this.temperatura = temperatura;
        this.falhaResfriamento = falhaResfriamento;
    }
}