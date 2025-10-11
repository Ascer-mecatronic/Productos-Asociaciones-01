package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.TallaCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.TallaCalzadoRepository;

@Service
public class TallaCalzadoServiceImpl implements TallaCalzadoService{

    @Autowired
    private TallaCalzadoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<TallaCalzado> findAll() {
        return (List<TallaCalzado>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TallaCalzado> findByName(String name) {
       return repository.findByName(name);
    }

}
