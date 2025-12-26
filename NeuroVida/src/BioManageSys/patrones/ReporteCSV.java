package BioManageSys.patrones;

import BioManageSys.modelo.Equipo;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ReporteCSV implements GeneradorReporte {
    @Override
    public void generarReporte(List<Equipo> equipos, String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo + ".csv"))) {
            writer.println("id,nombre,estado,costo_usd,departamento");

            for (Equipo e : equipos) {
                writer.printf("%d,%s,%s,%.2f,%s%n",
                        e.getEquipoID(),
                        e.getNombreEquipo(),
                        e.getEstado(),
                        e.getCostoCompraUSD(),
                        e.getDepartamento() != null ? e.getDepartamento().getNombreDepartamento() : "sin depto");
            }
            System.out.println("reporte csv generado exitosamente en " + rutaArchivo + ".csv,");
        } catch (IOException e) {
            System.out.println("error al escribir archivo csv: " + e.getMessage());
        }
    }
}
