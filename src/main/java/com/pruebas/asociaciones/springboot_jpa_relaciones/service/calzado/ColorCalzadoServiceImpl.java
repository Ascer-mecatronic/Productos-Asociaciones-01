package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColorCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.ColorCalzadoRepository;

@Service
public class ColorCalzadoServiceImpl implements ColorCalzadoService{

    @Autowired
    private ColorCalzadoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<ColorCalzado> findAll() {
        return (List<ColorCalzado>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ColorCalzado> findByName(String name) {
        return repository.findByName(name);
    }

}
