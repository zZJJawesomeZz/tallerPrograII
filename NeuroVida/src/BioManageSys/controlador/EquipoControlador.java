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
        // asumimos que la implementacion del repositorio funciona correctamente
        this.equipoRepositorio = new EquipoRepositorioImple();
        this.observadores = new ArrayList<>();
    }

    // metodos para el patron observer
    public void agregarObservador(Observador obs) {
        observadores.add(obs);
    }

    private void notificarObservadores(String mensaje) {
        for (Observador obs : observadores) {
            obs.notificar(mensaje);
        }
    }

    // metodos de negocio
    public void registrarNuevoEquipo(Equipo equipo) {
        try {
            equipoRepositorio.registrarEquipo(equipo);
            // podriamos notificar aqui tambien si fuera necesario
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

    // requisito: cambiar estado y notificar (observer)
    // estados criticos: "en reparacion", "baja"
    public void cambiarEstadoEquipo(int idEquipo, String nuevoEstado) {
        try {
            Equipo equipo = equipoRepositorio.buscarEquipoPorID(idEquipo);
            if (equipo != null) {
                equipo.setEstado(nuevoEstado);
                equipoRepositorio.editarEquipo(equipo);
                
                // logica de notificacion segun requisito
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

    // requisito: consultas avanzadas con java streams
    public List<Equipo> filtrarEquiposPorDepartamento(String nombreDepartamento) {
        List<Equipo> todos = obtenerTodosLosEquipos();
        // uso basico de streams y lambdas
        return todos.stream()
                .filter(e -> e.getDepartamento().getNombreDepartamento().equalsIgnoreCase(nombreDepartamento))
                .collect(Collectors.toList());
    }

    public List<Equipo> obtenerEquiposPorMantenimientoVencido() {
        // ejemplo basico simulado, aqui podriamos comparar fechas
        List<Equipo> todos = obtenerTodosLosEquipos();
        return todos.stream()
                .filter(e -> e.getEstado().equalsIgnoreCase("mantenimiento vencido"))
                .collect(Collectors.toList());
    }
}
