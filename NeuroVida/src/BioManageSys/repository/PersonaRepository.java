package BioManageSys.repository;

import BioManageSys.modelo.Persona;
import java.util.List;

public interface PersonaRepository
    {
        void registrarPersona(Persona persona);
        Persona buscarPersonaPorID(int personaID);
        List<Persona> mostrarTodasLasPersonas();
        void editarPersona(Persona persona);
    }
