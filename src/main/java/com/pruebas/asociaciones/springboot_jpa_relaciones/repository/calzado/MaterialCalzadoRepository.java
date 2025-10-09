package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.MaterialCalzado;

public interface MaterialCalzadoRepository extends CrudRepository<MaterialCalzado, Long>{
    Optional<MaterialCalzado> findByName(String name);
}
