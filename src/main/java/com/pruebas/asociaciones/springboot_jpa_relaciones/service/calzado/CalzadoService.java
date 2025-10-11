package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.Calzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.CalzadoRequest;

public interface CalzadoService {

    List<Calzado> findAll();

    Optional<Calzado>findById(Long id);

    Calzado save(CalzadoRequest calzadoRequest);

    Optional<Calzado> update(CalzadoRequest calzadoRequest);

    Optional<Calzado> delete(Long id);

}
