package BioManageSys.repository;

import BioManageSys.modelo.Departamento;
import java.util.List;

public interface DepartamentoRepository
    {
        void registrarDepartamento(Departamento departamento);
        Departamento buscarDepartamentoPorID(int departamentoID);
        List<Departamento> mostrarTodosLosDepartamentos();
        void editarDepartamento(Departamento departamento);
    }
