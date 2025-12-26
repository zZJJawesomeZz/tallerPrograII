package BioManageSys.controlador;

import BioManageSys.modelo.Equipo;
import BioManageSys.repository.EquipoRepository;
import BioManageSys.repository.EquipoRepositorioImple;
import BioManageSys.patrones.Observador;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EquipoControlador {
    private EquipoRepository equipoRepositorio;
    private List<Observador> observadores;

    public EquipoControlador() {
        // this.equipoRepositorio = new EquipoRepositorioImple();
        this.equipoRepositorio = new BioManageSys.repository.MockEquipoRepository();
        this.observadores = new ArrayList<>();
    }

    public void agregarObservador(Observador obs) {
        observadores.add(obs);
    }

    private void notificarObservadores(String mensaje) {
        for (Observador obs : observadores) {
            obs.notificar(mensaje);
        }
    }

    public void registrarNuevoEquipo(Equipo equipo) {
        try {
            equipoRepositorio.registrarEquipo(equipo);
        } catch (Exception e) {
            System.out.println("error al registrar equipo," + e.getMessage());
        }
    }

    public List<Equipo> obtenerTodosLosEquipos() {
        try {
            return equipoRepositorio.mostrarTodosLosEquipos();
        } catch (Exception e) {
            System.out.println("error al listar equipos," + e.getMessage());
            return new ArrayList<>();
        }
    }

    public Equipo buscarEquipo(int id) {
        try {
            return equipoRepositorio.buscarEquipoPorID(id);
        } catch (Exception e) {
            System.out.println("error al buscar equipo," + e.getMessage());
            return null;
        }
    }

    public void cambiarEstadoEquipo(int idEquipo, String nuevoEstado) {
        try {
            Equipo equipo = equipoRepositorio.buscarEquipoPorID(idEquipo);
            if (equipo != null) {
                equipo.setEstado(nuevoEstado);
                equipoRepositorio.editarEquipo(equipo);

                if (nuevoEstado.equalsIgnoreCase("en reparacion") || nuevoEstado.equalsIgnoreCase("baja")) {
                    notificarObservadores("alerta equipo id " + idEquipo + " cambio de estado a " + nuevoEstado);
                }
            } else {
                System.out.println("equipo no encontrado");
            }
        } catch (Exception e) {
            System.out.println("error al actualizar estado," + e.getMessage());
        }
    }

    public List<Equipo> filtrarEquiposPorDepartamento(String nombreDepartamento) {
        List<Equipo> todos = obtenerTodosLosEquipos();
        return todos.stream()
                .filter(e -> e.getDepartamento().getNombreDepartamento().equalsIgnoreCase(nombreDepartamento))
                .collect(Collectors.toList());
    }

    public List<Equipo> obtenerEquiposPorMantenimientoVencido() {
        List<Equipo> todos = obtenerTodosLosEquipos();
        return todos.stream()
                .filter(e -> e.getEstado().equalsIgnoreCase("mantenimiento vencido"))
                .collect(Collectors.toList());
    }
}
