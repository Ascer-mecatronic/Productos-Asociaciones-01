package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.TallaCalzado;

public interface TallaCalzadoService {

    List<TallaCalzado> findAll();

    Optional<TallaCalzado> findByName(String name);

}
