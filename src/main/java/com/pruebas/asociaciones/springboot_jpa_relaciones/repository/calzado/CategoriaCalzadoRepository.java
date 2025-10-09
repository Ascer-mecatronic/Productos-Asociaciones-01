package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.CategoriaCalzado;

public interface CategoriaCalzadoRepository extends CrudRepository<CategoriaCalzado, Long>{
    Optional<CategoriaCalzado> findByName(String name);
}
