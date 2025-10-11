package com.pruebas.asociaciones.springboot_jpa_relaciones.helpers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.web.multipart.MultipartFile;
import com.pruebas.asociaciones.springboot_jpa_relaciones.exeptions.HandleFileException;

public class ImagesMetodImpl implements ImagesMethod {

    @Override
    public String generateNewFileName(MultipartFile file, String url) throws IOException {
        String fileName = UUID.randomUUID().toString();
        byte[] bytes = file.getBytes();

        String originalFileName = file.getOriginalFilename();

        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String newFileName = fileName + fileExtension;

        File folder = new File(url);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        Path path = Paths.get(url + "\\" + newFileName);
        Files.write(path, bytes);
        return newFileName;
    }

    @Override
    public void deleteFileByUpdate(String uri, String imgUri) throws IOException {
        Path pathDelete = Paths.get(uri + "\\" + imgUri);
        if (Files.exists(pathDelete)) {
            System.out.println("EL ARCHIVO EXISTE EN EL DIRECTORIO Y SE BORRARA PARA ACTUALIZAR");
                Files.deleteIfExists(pathDelete); 
        }
    }

    @Override
    public void garbageDeleteFiles(String uri, List<String> list) {
        File directorio = new File(uri);
        if (directorio.exists() && directorio.isDirectory()) {
            // obtenemos en un stream los uris del directorio
            Stream<String> urisDirectory = Arrays.asList(directorio.list()).stream();
            // filtramos en una lista los elementos del directorio que no coincidan con la
            // lista de uris traida de la bd
            List<String> urisDelete = urisDirectory.filter(uris -> !list.contains(uris)).collect(Collectors.toList());
            System.out.println("Elementos encontados= " + urisDelete.size() + " -------->" + urisDelete);
            if (urisDelete.size() != 0) {
                urisDelete.forEach(u -> {
                    Path pathDelete = Paths.get(uri + "\\" + u);
                    try {
                        Files.deleteIfExists(pathDelete);
                    } catch (IOException e) {
                        throw new HandleFileException("Error al borrar archivos");
                    }
                });
            }
            System.out.println("numero de elementos residuales eliminados con exito = " + urisDelete.size());
        } else {
            directorio.mkdirs();
        }
    }

}
