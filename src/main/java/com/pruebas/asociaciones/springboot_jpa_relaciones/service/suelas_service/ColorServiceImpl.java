package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Color;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.ColorRepository;

@Service
public class ColorServiceImpl implements ColorService{

    @Autowired
    private ColorRepository cRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Color> findAll() {
        return (List<Color>) cRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Color> findByName(String name) {
        return cRepository.findByName(name);
    }

}
