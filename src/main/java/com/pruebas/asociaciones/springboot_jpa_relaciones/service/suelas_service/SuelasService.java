package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;

public interface SuelasService {

    List<Suela> findAll();

    //boolean existByName(String name);

    Optional<Suela> findById(Long id); 

    Suela save(SuelaRequest suelaRequest) ;

    Optional<Suela> update(SuelaRequest suelaRequest);

    Optional<Suela> delete(Long id);

}
