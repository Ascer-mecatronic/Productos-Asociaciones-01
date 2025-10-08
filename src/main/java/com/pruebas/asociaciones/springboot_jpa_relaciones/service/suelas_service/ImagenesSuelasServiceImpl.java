package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.pruebas.asociaciones.springboot_jpa_relaciones.exeptions.FileReadException;
import com.pruebas.asociaciones.springboot_jpa_relaciones.exeptions.FileWriteException;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.ImagenesSuelas;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.ImagenesSuelasRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.SuelaRepository;

@Service
public class ImagenesSuelasServiceImpl implements ImagenesSuelasService{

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
    @Transactional
    public List<ImagenesSuelas> saveImgSuelas(SuelaRequest suelaRequest) {
       List<ImagenesSuelas> imgSuelas = new ArrayList<>();

       if (!suelaRequest.getId().equals(0L)) {
        Optional<Suela> opSuela = suelaRepository.findById(suelaRequest.getId());
        opSuela.ifPresent(suela -> {
            suela.getImagenesSuelas().forEach(img -> {
                Path pathDelete = Paths.get("C:\\reactRepo\\react-inheritance-asociasiones\\public\\suelas-galery\\" + img.getUri());
                if (Files.exists(pathDelete)) {
                    System.out.println("EL ARCHIVO EXISTE*******************xxxxxxxxxxxxxxxx");
                        try {
                            Files.deleteIfExists(pathDelete);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                }
            });
        });
        
       }
       try {

            for (MultipartFile file : suelaRequest.getFiles()) {

                String fileName = UUID.randomUUID().toString();
                byte[] bytes = file.getBytes();

                String originalFileName = file.getOriginalFilename();

                String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
                String newFileName = fileName + fileExtension;

                File folder = new File("C:\\reactRepo\\react-inheritance-asociasiones\\public\\suelas-galery");
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                Path path = Paths
                        .get("C:\\reactRepo\\react-inheritance-asociasiones\\public\\suelas-galery\\" + newFileName);
                Files.write(path, bytes);

                ImagenesSuelas img = new ImagenesSuelas();
                img.setUri(newFileName);
                imgSuelas.add(img);
            }

            return imgSuelas;

        } catch (IOException e) {
            throw new FileReadException("Error al leer el archivo");
        } catch (InvalidPathException e) {
            throw new FileWriteException("Error al cargar imagen");
        } catch (IllegalArgumentException e) {
            throw new FileWriteException("Error al cargar imagen, posibles archivos incompatibles");
        } catch (UnsupportedOperationException e) {
            throw new FileWriteException("Error al cargar imagen, accion no disponible");
        }       
    }

    @Override
    @Transactional
    public int garbageImgSuelas() {
        int counter = 0;
        File directorio = new File("C:\\reactRepo\\react-inheritance-asociasiones\\public\\suelas-galery");
        if (directorio.exists() && directorio.isDirectory()) {
            // obtenemos en un stream los uris del directorio
            Stream<String> urisDirectory = Arrays.asList(directorio.list()).stream();
            // traemos de la bd las uris en una lista string
            List<String> urisBd = this.findAll().stream().map(img -> img.getUri())
                    .collect(Collectors.toList());
            // filtramos en una lista los elementos del directorio que no coincidan con la
            // lista de uris traida de la bd
            List<String> urisDelete = urisDirectory.filter(uris -> !urisBd.contains(uris)).collect(Collectors.toList());
            System.out.println("Elementos encontados= " + urisDelete.size() + " -------->" + urisDelete);
            int urisDeleted = urisDelete.size();
            if (urisDelete.size() != 0) {
                urisDelete.forEach(uri -> {
                    Path pathDelete = Paths
                            .get("C:\\reactRepo\\react-inheritance-asociasiones\\public\\suelas-galery\\" + uri);
                    try {
                        Files.deleteIfExists(pathDelete);
                    } catch (IOException e) {
                        throw new FileReadException("Error al borrar archivos");
                    }
                });
            }
            System.out.println("Elementos eliminados con exito = " + urisDeleted);
            return urisDeleted;
        } else {
            directorio.mkdirs();
        }
        return counter;
    }
}
