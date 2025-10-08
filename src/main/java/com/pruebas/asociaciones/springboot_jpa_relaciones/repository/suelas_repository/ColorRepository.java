package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Color;

public interface ColorRepository extends CrudRepository<Color, Long>{

    Optional<Color> findByName(String name);
}
