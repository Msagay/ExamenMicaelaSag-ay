package src.smAntDron2K25;

public class smHSoldado implements smIHormiga {

    private boolean smEstadoVida = true; 

    public boolean smComer(smAlimento smAlimentoComer) {

        boolean smVive = smAlimentoComer instanceof smCarnivoro;

        if (smVive) {
            System.out.println(" [+] Hormiga Soldado VIVE (Comió " + smAlimentoComer + ").");
        } else {
            this.smEstadoVida = false;
            System.out.println(" [-] Hormiga Soldado MUERE (Comió " + smAlimentoComer + ").");
        }
        return smVive;
    }


    public boolean smGetEstadoVida() {
        return smEstadoVida;
    }
}
