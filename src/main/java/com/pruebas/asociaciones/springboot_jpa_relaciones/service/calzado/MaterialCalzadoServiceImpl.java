package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.MaterialCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.MaterialCalzadoRepository;

@Service
public class MaterialCalzadoServiceImpl implements MaterialCalzadoService{

    @Autowired
    private MaterialCalzadoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<MaterialCalzado> findAll() {
        return (List<MaterialCalzado>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialCalzado> findByName(String name) {
        return repository.findByName(name);
    }

}
