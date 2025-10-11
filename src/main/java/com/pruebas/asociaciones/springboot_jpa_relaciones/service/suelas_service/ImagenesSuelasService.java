package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.List;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.ImagenesSuelas;

public interface ImagenesSuelasService {

    List<ImagenesSuelas> findAll();

    List<ImagenesSuelas> saveImgSuelas(SuelaRequest suelaRequest);

    void garbageImgSuelas();

}
