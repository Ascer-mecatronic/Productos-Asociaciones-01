package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.MaterialCalzado;

public interface MaterialCalzadoService {

    List<MaterialCalzado> findAll();

    Optional<MaterialCalzado> findByName(String name);

}
