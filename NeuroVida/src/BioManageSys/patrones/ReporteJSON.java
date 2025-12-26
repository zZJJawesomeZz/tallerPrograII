package BioManageSys.patrones;

import BioManageSys.modelo.Equipo;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ReporteJSON implements GeneradorReporte {
    @Override
    public void generarReporte(List<Equipo> equipos, String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaArchivo + ".json"))) {
            writer.println("[");
            for (int i = 0; i < equipos.size(); i++) {
                Equipo e = equipos.get(i);
                writer.println("  {");
                writer.println("    \"id\": " + e.getEquipoID() + ",");
                writer.println("    \"nombre\": \"" + e.getNombreEquipo() + "\",");
                writer.println("    \"estado\": \"" + e.getEstado() + "\",");
                writer.println("    \"costo\": " + e.getCostoCompraUSD());
                writer.print("  }");

                if (i < equipos.size() - 1) {
                    writer.println(",");
                } else {
                    writer.println("");
                }
            }
            writer.println("]");
            System.out.println("reporte json generado exitosamente en " + rutaArchivo + ".json,");
        } catch (IOException e) {
            System.out.println("error al escribir archivo json: " + e.getMessage());
        }
    }
}
