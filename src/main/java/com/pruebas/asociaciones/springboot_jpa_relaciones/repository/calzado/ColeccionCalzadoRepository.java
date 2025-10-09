package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColeccionCalzado;

public interface ColeccionCalzadoRepository extends CrudRepository<ColeccionCalzado, Long>{
    Optional<ColeccionCalzado> findByName(String name);
}
