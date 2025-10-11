package com.pruebas.asociaciones.springboot_jpa_relaciones.helpers;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ImagesMethod {

    String generateNewFileName(MultipartFile file, String url) throws IOException; 

    void deleteFileByUpdate(String uri, String imgUri) throws IOException;

    void garbageDeleteFiles(String uri, List<String> list);
}
