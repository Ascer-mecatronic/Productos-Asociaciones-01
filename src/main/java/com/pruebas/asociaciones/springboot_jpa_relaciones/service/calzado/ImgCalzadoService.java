package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.List;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ImagenesCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.CalzadoRequest;

public interface ImgCalzadoService {

    List<ImagenesCalzado> findAll();

    List<ImagenesCalzado> saveImage(CalzadoRequest calzadoRequest);

    void garbageImgCalzado();

}
