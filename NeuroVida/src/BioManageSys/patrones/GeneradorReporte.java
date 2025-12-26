package BioManageSys.patrones;

import BioManageSys.modelo.Equipo;
import java.util.List;

public interface GeneradorReporte {
    void generarReporte(List<Equipo> equipos, String rutaArchivo);
}
