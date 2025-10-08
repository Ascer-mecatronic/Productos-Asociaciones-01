package com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;


public interface SuelaRepository extends CrudRepository<Suela,Long>{

    @Query("select s from Suela s left join fetch s.tallas where s.name=?1")
    Optional<Suela> findOneWithTallas(String name);

    //boolean existByName(String name);
}
