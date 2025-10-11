package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.pruebas.asociaciones.springboot_jpa_relaciones.exeptions.HandleFileException;
import com.pruebas.asociaciones.springboot_jpa_relaciones.helpers.ImagesMethod;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.ImagenesSuelas;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.ImagenesSuelasRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.SuelaRepository;

@Service
public class ImagenesSuelasServiceImpl implements ImagenesSuelasService{

    private static final String URI = "C:\\reactRepo\\react-inheritance-asociasiones\\public\\suelas-galery";
    private static final String ERROR_MSG = "Error o fallo en la operacion de manejo de multipartfiles de manejo de imagenes";
    @Autowired
    private ImagesMethod imagesMethod;

    @Autowired
    private SuelaRepository suelaRepository;

    @Autowired
    private ImagenesSuelasRepository imgRepository;

    @Transactional(readOnly = true)
    @Override
    public List<ImagenesSuelas> findAll() {
        return (List<ImagenesSuelas>)imgRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ImagenesSuelas> saveImgSuelas(SuelaRequest suelaRequest) {
       List<ImagenesSuelas> imgSuelas = new ArrayList<>();

       if (!suelaRequest.getId().equals(0L)) {
        Optional<Suela> opSuela = suelaRepository.findById(suelaRequest.getId());
        opSuela.ifPresent(suela -> {
            suela.getImagenesSuelas().forEach(img -> {
                try {
                    imagesMethod.deleteFileByUpdate(URI, img.getUri());
                } catch (IOException e) {
                    throw new HandleFileException(ERROR_MSG);
                }
            });
        });    
       }
       try {
            for (MultipartFile file : suelaRequest.getFiles()) {
                imgSuelas.add(new ImagenesSuelas(imagesMethod.generateNewFileName(file, URI)));
            }
            return imgSuelas;
        } catch (IOException e) {
            throw new HandleFileException(ERROR_MSG);
        }       
    }

    @Override
    @Transactional(readOnly = true)
    public void garbageImgSuelas() {
        // traemos de la bd las uris en una lista string
        List<String> urisBd = this.findAll().stream().map(img -> img.getUri())
                .collect(Collectors.toList());
            imagesMethod.garbageDeleteFiles(URI, urisBd);
    }
}
