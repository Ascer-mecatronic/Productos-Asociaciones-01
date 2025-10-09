package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.Calzado;

public interface CalzadoRepository extends CrudRepository<Calzado, Long> {

    @Query("select c from Calzado c left join fetch c.tallaCalzados where c.name=?1")
    Optional<Calzado> findOneWithTallaCalzados (String name);

}
