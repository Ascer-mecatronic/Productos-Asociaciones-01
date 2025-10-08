package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.dto.ListAttributesSuelasDto;

@Service
public class ListAttributesSuelasService {

    @Autowired
    private TallaService tallaService;

    @Autowired
    private TamanioService tamanioService;

    @Autowired
    private TipoService tipoService;

    @Autowired
    private ColorService colorService;

    @Transactional(readOnly = true)
    public ListAttributesSuelasDto getListAttributes(){
        return new ListAttributesSuelasDto(tallaService.findAll(), tipoService.findAll(), 
        tamanioService.findAll(), colorService.findAll());
    }

}
