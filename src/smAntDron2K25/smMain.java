package src.smAntDron2K25;

public class smMain {

    private static final String smNOMBRE = "Micaela Sagñay";
    private static final String smCEDULA = "1754737557";

    private static final String smCOORD_OBJ1 = "Coord-05";
    private static final String smCOORD_OBJ2 = "Coord-07";

    public static void main(String[] smArgs) {
        smMain smApp = new smMain();
        smApp.smIniciarSistema();
    }

    private void smIniciarSistema() {

        System.out.println("==============================================");
        System.out.println("       PROYECTO ANTDRON2K25 - EXAMEN FINAL    ");
        System.out.println("==============================================");
        System.out.println("[+] INFORMACIÓN: ");
        System.out.println("Nombre: " + smNOMBRE);
        System.out.println("Cédula: " + smCEDULA);
        System.out.println("Coordenadas a Destruir (Basado en 57): " + smCOORD_OBJ1 + " y " + smCOORD_OBJ2);
        System.out.println("==============================================");

        
        smGestionarSupervivenciaPiloto();

        
        smLeerArchivoCoordenadas();
    }

    private void smGestionarSupervivenciaPiloto() {
        smHSoldado smPiloto = new smHSoldado();
        smCarnivoro smCarnivoro = new smCarnivoro();
    
        
        System.out.println("\n[+] GESTIÓN DE SUPERVIVENCIA DEL PILOTO:");
        
        smPiloto.smComer(smCarnivoro); 
        
        System.out.println("==============================================");
    }
    
  
    private void smLeerArchivoCoordenadas() {
        String[] smLineasSimuladas = {
            "Coord-01;01-02;;;;a+",
            "Coord-05;04-08;;05-10;abcdt+;Barco", 
            "Coord-07;03-06;;;;abcd*;Dron", 
            "Coord-09;01-02;;;;ab*",
            "Coord-03;;03-06;;abc;Avión"
        };
        
        smAntCiberDron smDron = new smAntCiberDron(null); 

        System.out.println("\n[+] COORDENADAS UCRANIANAS A DESTRUIR:");
        System.out.printf("%-10s | %-12s | %-12s | %s\n", "Loading", "Geoposición", "Tipo Arsenal", "Acción"); 
        System.out.println("-------------------------------------------------------");

        for (String smLinea : smLineasSimuladas) {
            String[] smPartes = smLinea.split(";");
            String smGeoposicion = smPartes[0];
            String smTipoArsenal = smPartes.length > 5 ? smPartes[5] : "N/A";
            String smAccion = smPartes.length > 4 ? smPartes[4] : "N/A";
            
            System.out.printf("%-10s |", "100%"); 

            boolean smResultado = smDron.smBuscar(smGeoposicion, smAccion);

            if (smResultado) {
                System.out.printf(" %-12s | %-12s | %s (true)\n", smGeoposicion, smTipoArsenal, smAccion); 
            } else {
                System.out.printf(" %-12s | %-12s | NO DESTRUIDO (false)\n", smGeoposicion, smTipoArsenal);
            }
        }
        System.out.println("==============================================");
    }
}
