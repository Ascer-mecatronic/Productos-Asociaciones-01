package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.CategoriaCalzado;

public interface CategoriaCalzadoService {

    List<CategoriaCalzado> findAll();

    Optional<CategoriaCalzado> findByName(String name);

}
