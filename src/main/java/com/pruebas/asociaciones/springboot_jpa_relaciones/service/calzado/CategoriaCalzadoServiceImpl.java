package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.CategoriaCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.CategoriaCalzadoRepository;

@Service
public class CategoriaCalzadoServiceImpl implements CategoriaCalzadoService{

    @Autowired
    private CategoriaCalzadoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaCalzado> findAll() {
       return (List<CategoriaCalzado>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoriaCalzado> findByName(String name) {
        return repository.findByName(name);
    }

}
