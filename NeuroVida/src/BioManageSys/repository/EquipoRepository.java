package BioManageSys.repository;

import BioManageSys.modelo.Equipo;
import java.util.List;

public interface EquipoRepository
    {
        void registrarEquipo(Equipo equipo);
        Equipo buscarEquipoPorID(int equipoID);
        List<Equipo> mostrarTodosLosEquipos();
        void editarEquipo(Equipo equipo);
    }
