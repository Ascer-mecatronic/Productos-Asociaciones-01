package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Color;

public interface ColorService {

    List<Color> findAll();

    Optional<Color> findByName(String name);

}
