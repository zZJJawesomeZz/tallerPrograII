package BioManageSys.repository;

import BioManageSys.modelo.Categoria;
import BioManageSys.modelo.Departamento;
import BioManageSys.modelo.Equipo;
import BioManageSys.modelo.Persona;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MockEquipoRepository implements EquipoRepository {

    private List<Equipo> baseDeDatosMemoria;

    public MockEquipoRepository() {
        this.baseDeDatosMemoria = new ArrayList<>();
        inicializarDatosPrueba();
    }

    private void inicializarDatosPrueba() {
        Categoria catC = new Categoria(1, "diagnostico");
        Departamento depC = new Departamento(1, "cardiologia");
        Persona perC = new Persona(1, depC, "dr. house", 111, "jefe");

        baseDeDatosMemoria.add(new Equipo(101, catC, depC, perC, "electrocardiografo v1",
                5000.0f, LocalDate.now().minusYears(2), 10, "operativo"));

        Categoria catL = new Categoria(2, "laboratorio");
        Departamento depL = new Departamento(2, "hematologia");
        Persona perL = new Persona(2, depL, "lic. perez", 222, "tecnico");

        baseDeDatosMemoria.add(new Equipo(102, catL, depL, perL, "microscopio electronico",
                12000.0f, LocalDate.now().minusMonths(6), 15, "operativo"));

        baseDeDatosMemoria.add(new Equipo(103, catC, depC, perC, "monitor de signos vitales",
                3000.0f, LocalDate.now().minusYears(5), 7, "mantenimiento vencido"));
    }

    @Override
    public void registrarEquipo(Equipo equipo) {
        baseDeDatosMemoria.add(equipo);
        System.out.println("[mock db] equipo registrado en memoria: " + equipo.getNombreEquipo());
    }

    @Override
    public Equipo buscarEquipoPorID(int equipoID) {
        return baseDeDatosMemoria.stream()
                .filter(e -> e.getEquipoID() == equipoID)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Equipo> mostrarTodosLosEquipos() {
        return new ArrayList<>(baseDeDatosMemoria);
    }

    @Override
    public void editarEquipo(Equipo equipo) {
        Equipo existente = buscarEquipoPorID(equipo.getEquipoID());
        if (existente != null) {
            System.out.println("[mock db] equipo actualizado: " + equipo.getNombreEquipo());
        }
    }
}
