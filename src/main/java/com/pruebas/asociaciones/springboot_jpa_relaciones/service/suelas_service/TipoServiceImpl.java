package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tipo;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.TipoRepository;

@Service
public class TipoServiceImpl implements TipoService{

    @Autowired
    private TipoRepository tipoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Tipo> findAll() {
        return (List<Tipo>) tipoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tipo> findByName(String name) {
        return tipoRepository.findByName(name);
    }

}
