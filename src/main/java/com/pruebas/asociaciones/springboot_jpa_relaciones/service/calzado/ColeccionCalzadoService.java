package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColeccionCalzado;

public interface ColeccionCalzadoService {

    List<ColeccionCalzado> findAll();

    Optional<ColeccionCalzado> findByName(String name);

}
