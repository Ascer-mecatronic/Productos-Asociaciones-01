package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.pruebas.asociaciones.springboot_jpa_relaciones.exeptions.HandleFileException;
import com.pruebas.asociaciones.springboot_jpa_relaciones.helpers.ImagesMethod;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.Calzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ImagenesCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.CalzadoRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.CalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.ImagenesCalzadoRepository;

public class ImgCalzadoServiceImpl implements ImgCalzadoService {

    private static final String URI = "C:\\reactRepo\\react-inheritance-asociasiones\\public\\calzado-galery";
    private static final String ERROR_MSG = "Error o fallo en la operacion de manejo de multipartfiles de manejo de imagenes";

    @Autowired
    private ImagesMethod imagesMethod;

    @Autowired
    private CalzadoRepository calzadoRepository;

    @Autowired
    private ImagenesCalzadoRepository imgCalzRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ImagenesCalzado> findAll() {
        return (List<ImagenesCalzado>) imgCalzRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ImagenesCalzado> saveImage(CalzadoRequest calzadoRequest) {
        List<ImagenesCalzado> imgCalzado = new ArrayList<>();
        if (!calzadoRequest.getId().equals(0L)) {
            Optional<Calzado> opCalzdo = calzadoRepository.findById(calzadoRequest.getId());
            opCalzdo.ifPresent(calz -> {
                calz.getImagenesCalzados().forEach(img -> {
                    try {
                        imagesMethod.deleteFileByUpdate(URI, img.getUri());
                    } catch (IOException e) {
                        throw new HandleFileException(ERROR_MSG);
                    }
                });
            });
        }
        try {
            for (MultipartFile file : calzadoRequest.getFiles()) {
                imgCalzado.add(new ImagenesCalzado(imagesMethod.generateNewFileName(file, URI)));
            }
            return imgCalzado;
        } catch (IOException e) {
            throw new HandleFileException(ERROR_MSG);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public void garbageImgCalzado() {
        // traemos de la bd las uris en una lista string
        List<String> urisBd = this.findAll().stream().map(img -> img.getUri())
                .collect(Collectors.toList());
        imagesMethod.garbageDeleteFiles(URI, urisBd);
    }

}
