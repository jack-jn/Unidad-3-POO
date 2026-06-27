package pe.edu.upeu.service;

import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.repository.VehiculoRepository;

import java.util.List;

public class VehiculoService {

    private final VehiculoRepository repository =
            new VehiculoRepository();

    public List<Vehiculo> listar() {

        return repository.listar();
    }

    public boolean guardar(String nombre) {

        return repository.guardar(nombre);
    }

    public boolean eliminar(int id) {

        return repository.eliminar(id);
    }

}