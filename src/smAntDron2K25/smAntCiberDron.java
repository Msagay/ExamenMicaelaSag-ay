package src.smAntDron2K25;

public class smAntCiberDron implements smIIA {

    private smHSoldado smPiloto;

    private smBombaBBA smBomba;

    public smAntCiberDron(smHSoldado smPiloto) {
        this.smPiloto = smPiloto;
        this.smBomba = new smBombaBBA();
    }

    public boolean smBuscar(String smGeoposicion, String smTipoArsenal) {

        if (smGeoposicion.equals("Coord-05") || smGeoposicion.equals("Coord-07")) {
            
            boolean smExplota = smBomba.smActivarBomba(smTipoArsenal);

            if (smExplota) {

                System.out.println(" [INFO] La bomba 'BBA' EXPLOTA en: " + smGeoposicion);
                return true; 
            }
        }
        return false;
    }
    
    public smHSoldado smGetPiloto() {
        return smPiloto;
    }
}
