package src.smAntDron2K25;

public abstract class smAlimento {

    private String smNombreAlimento;

    public smAlimento(String smNombreAlimento) {
        this.smNombreAlimento = smNombreAlimento;
    }

    @Override
    public String toString() {
        return smNombreAlimento;
    }
}
