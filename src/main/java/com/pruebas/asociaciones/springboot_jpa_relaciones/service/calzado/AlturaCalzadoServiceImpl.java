package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.AlturaCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.AlturaCalzadoRepository;

@Service
public class AlturaCalzadoServiceImpl  implements AlturaCalzadoService{

    @Autowired
    private AlturaCalzadoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<AlturaCalzado> findAll() {
        return (List<AlturaCalzado>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AlturaCalzado> findByName(String name) {
       return repository.findByName(name);
    }

}
