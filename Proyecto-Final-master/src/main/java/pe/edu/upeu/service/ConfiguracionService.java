package pe.edu.upeu.service;

import pe.edu.upeu.model.Configuracion;
import pe.edu.upeu.repository.ConfiguracionRepository;

public class ConfiguracionService {

    private final ConfiguracionRepository repository =
            new ConfiguracionRepository();

    public Configuracion obtenerConfiguracion() {

        return repository.obtenerConfiguracion();
    }

    public boolean actualizarConfiguracion(
            Configuracion configuracion) {

        return repository.actualizarConfiguracion(
                configuracion
        );
    }
}