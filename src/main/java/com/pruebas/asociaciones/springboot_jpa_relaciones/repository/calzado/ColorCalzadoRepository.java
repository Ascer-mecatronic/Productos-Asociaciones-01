package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColorCalzado;


public interface ColorCalzadoRepository extends CrudRepository<ColorCalzado, Long>{

    Optional<ColorCalzado>findByName(String name);

}
