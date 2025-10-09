package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.TallaCalzado;

public interface TallaCalzadoRepository extends CrudRepository<TallaCalzado, Long> {

    Optional<TallaCalzado>findByName(String name);
}
