package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColeccionCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.ColeccionCalzadoRepository;

@Service
public class ColeccionCalzadoServiceImpl implements ColeccionCalzadoService{

    @Autowired
    private ColeccionCalzadoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<ColeccionCalzado> findAll() {
        return (List<ColeccionCalzado>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ColeccionCalzado> findByName(String name) {
        return repository.findByName(name);
    }

}
