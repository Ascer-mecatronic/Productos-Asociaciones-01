package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Talla;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.TallaRepository;

@Service
public class TallaServiceImpl implements TallaService{

    @Autowired
    private TallaRepository tRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Talla> findAll() {
        return (List<Talla>) tRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Talla> findByName(String name) {
        return tRepository.findByName(name);
    }


}
