package BioManageSys.vista;

import BioManageSys.controlador.EquipoControlador;
import BioManageSys.modelo.Categoria;
import BioManageSys.modelo.Departamento;
import BioManageSys.modelo.Equipo;
import BioManageSys.modelo.Persona;
import BioManageSys.patrones.NotificadorAdmin;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private Scanner scanner;
    private EquipoControlador equipoControlador;

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.equipoControlador = new EquipoControlador();

        // configuramos el observer
        this.equipoControlador.agregarObservador(new NotificadorAdmin());
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            try {
                String entrada = scanner.nextLine();
                int opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1:
                        listarEquipos();
                        break;
                    case 2:
                        registrarEquipo();
                        break;
                    case 3:
                        cambiarEstado();
                        break;
                    case 4:
                        reportesAvanzados();
                        break;
                    case 5:
                        salir = true;
                        System.out.println("saliendo del sistema,");
                        break;
                    default:
                        System.out.println("opcion no valida, intente de nuevo");
                }
            } catch (NumberFormatException e) {
                System.out.println("por favor ingrese un numero valido");
            } catch (Exception e) {
                System.out.println("ocurrio un error inesperado, " + e.getMessage());
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n--- biomanage sys ---");
        System.out.println("1. ver inventario de equipos");
        System.out.println("2. registrar nuevo equipo");
        System.out.println("3. actualizar estado (mantenimiento/baja)");
        System.out.println("4. reportes y filtros");
        System.out.println("5. salir");
        System.out.println("seleccione una opcion:");
    }

    private void listarEquipos() {
        List<Equipo> equipos = equipoControlador.obtenerTodosLosEquipos();
        if (equipos.isEmpty()) {
            System.out.println("no hay equipos registrados,");
        } else {
            for (Equipo e : equipos) {
                // mostramos informacion basica en minusculas
                System.out.println(
                        "id: " + e.getEquipoID() + ", nombre: " + e.getNombreEquipo() + ", estado: " + e.getEstado());
            }
        }
    }

    private void registrarEquipo() {
        System.out.println("ingrese datos del equipo,");
        try {
            // nota: para simplificar, usaremos ids ficticios para categoria, depto y
            // persona por ahora
            // o crearemos objetos dummy, ya que el usuario dijo "como si todo funcionara"
            // asumiremos que existen ids 1 en base de datos para pruebas

            System.out.println("id del equipo (numero):");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.println("nombre del equipo:");
            String nombre = scanner.nextLine();

            System.out.println("costo en usd (numero):");
            float costo = Float.parseFloat(scanner.nextLine());

            System.out.println("vida util en annos (numero):");
            int vidaUtil = Integer.parseInt(scanner.nextLine());

            // simulamos objetos relacionados para poder crear el equipo
            // en un caso real habria que buscarlos en sus repositorios primero
            Categoria catMock = new Categoria(1, "general");
            Departamento deptoMock = new Departamento(1, "general");
            Persona personaMock = new Persona(1, deptoMock, "tecnico", 12345, "encargado");

            Equipo nuevoEquipo = new Equipo(id, catMock, deptoMock, personaMock, nombre, costo, LocalDate.now(),
                    vidaUtil, "operativo");

            equipoControlador.registrarNuevoEquipo(nuevoEquipo);
            System.out.println("equipo enviado a registro,");

        } catch (NumberFormatException e) {
            System.out.println("error en formato de numero, intente de nuevo");
        }
    }

    private void cambiarEstado() {
        System.out.println("ingrese id del equipo a actualizar:");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            System.out.println("ingrese nuevo estado (ej: en reparacion, baja, operativo):");
            String estado = scanner.nextLine();

            equipoControlador.cambiarEstadoEquipo(id, estado);
            System.out.println("solicitud de cambio de estado procesada,");
        } catch (NumberFormatException e) {
            System.out.println("id invalido,");
        }
    }

    private void reportesAvanzados() {
        System.out.println("--- reportes ---");
        System.out.println("1. filtrar por departamento");
        System.out.println("2. volver");

        try {
            String op = scanner.nextLine();
            if (op.equals("1")) {
                System.out.println("ingrese nombre departamento:");
                String depto = scanner.nextLine();
                List<Equipo> filtrados = equipoControlador.filtrarEquiposPorDepartamento(depto);
                System.out.println("equipos encontrados: " + filtrados.size());
                for (Equipo e : filtrados) {
                    System.out.println("- " + e.getNombreEquipo());
                }
            }
        } catch (Exception e) {
            System.out.println("error en reporte, " + e.getMessage());
        }
    }
}
