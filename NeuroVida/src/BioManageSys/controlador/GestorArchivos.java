package BioManageSys.controlador;

import BioManageSys.modelo.Equipo;
import BioManageSys.modelo.Categoria;
import BioManageSys.modelo.Departamento;
import BioManageSys.modelo.Persona;
import BioManageSys.controlador.EquipoControlador; // necesitamos enlazar con el de equipos para guardar

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivos {

    // metodo para importar inventario masivo desde csv
    public void cargarInventarioDesdeCSV(String rutaArchivo, EquipoControlador controlador) {
        String linea = "";
        String separador = ",";
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(separador);

                if (datos.length >= 5) {
                    int id = Integer.parseInt(datos[0].trim());
                    String nombre = datos[1].trim();
                    float costo = Float.parseFloat(datos[2].trim());
                    int vida = Integer.parseInt(datos[3].trim());
                    String estado = datos[4].trim();

                    Categoria cat = new Categoria(1, "general");
                    Departamento dep = new Departamento(1, "general");
                    Persona per = new Persona(1, dep, "importador", 123, "auto");

                    Equipo equipo = new Equipo(id, cat, dep, per, nombre, costo, LocalDate.now(), vida, estado);

                    controlador.registrarNuevoEquipo(equipo);
                    contador++;
                }
            }
            System.out.println("importacion finalizada, se cargaron " + contador + " equipos.");
        } catch (IOException e) {
            System.out.println("error al leer archivo csv: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("error de formato en el archivo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("error desconocido durante la importacion: " + e.getMessage());
        }
    }
}
