package BioManageSys.patrones;

public class ReporteFactory {

    public static GeneradorReporte crearGenerador(String tipo) {
        if (tipo.equalsIgnoreCase("csv")) {
            return new ReporteCSV();
        } else if (tipo.equalsIgnoreCase("json")) {
            return new ReporteJSON();
        } else {
            return null;
        }
    }
}
