package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Talla;

public interface TallaService {

    List<Talla> findAll();

    //Optional<Talla> findOneWhitProds(String name);

    //Optional<Talla> findById(Long id);

    Optional<Talla> findByName(String name);

    //Talla save(TallaRequest talla);

    //Optional<Talla> update(Talla talla, Long id);

    //Optional<Talla> delete(Long id);

    //Optional<Talla> deleteAll(Long id) throws AttributeTallaException;

 
}
