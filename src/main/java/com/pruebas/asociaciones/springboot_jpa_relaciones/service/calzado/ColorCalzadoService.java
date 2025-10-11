package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColorCalzado;

public interface ColorCalzadoService {

    List<ColorCalzado> findAll();

    Optional<ColorCalzado> findByName(String name);

}
