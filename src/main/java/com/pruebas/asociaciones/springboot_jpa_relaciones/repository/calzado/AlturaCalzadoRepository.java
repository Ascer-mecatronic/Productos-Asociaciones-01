package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.AlturaCalzado;

public interface AlturaCalzadoRepository extends CrudRepository<AlturaCalzado, Long>{
    Optional<AlturaCalzado> findByName(String name);
}
