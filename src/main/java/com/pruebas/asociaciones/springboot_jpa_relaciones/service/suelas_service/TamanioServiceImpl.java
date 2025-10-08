package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tamanio;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.TamanioRepository;

@Service
public class TamanioServiceImpl implements TamanioService {

    @Autowired
    private TamanioRepository tRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Tamanio> findAll() {
        return (List<Tamanio>) tRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tamanio> findByName(String name) {
        return tRepository.findByName(name);
    }

}
