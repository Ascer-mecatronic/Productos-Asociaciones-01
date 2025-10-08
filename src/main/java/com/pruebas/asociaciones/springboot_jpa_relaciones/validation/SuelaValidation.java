package com.pruebas.asociaciones.springboot_jpa_relaciones.validation;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.multipart.MultipartFile;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Color;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Talla;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tamanio;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tipo;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.ColorService;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.SuelasService;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.TallaService;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.TamanioService;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.TipoService;

@Component
public class SuelaValidation implements Validator {

    @Autowired
    private SuelasService suelasService;

    @Autowired
    private TallaService tallaService;

    @Autowired
    private TamanioService tamanioService;

    @Autowired
    private TipoService tipoService;

    @Autowired
    private ColorService colorService;

    @Override
    public boolean supports(Class<?> clazz) {
        return SuelaRequest.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        SuelaRequest suela = (SuelaRequest) target;

        if (suela.getId() == null) {
            errors.rejectValue("id", null, "No puede ser nulo");
        } else if (!suela.getId().equals(0L)) {
            Optional<Suela> opSuela = suelasService.findById(suela.getId());
            if (!opSuela.isPresent()) {
                errors.rejectValue("id", null, "Producto inexistente en inventario");
            }
        }

        if (suela.getName().isBlank() || suela.getName() == null) {
            errors.rejectValue("name", null, "No puede ser nulo");
        }

        if (suela.getPrecio() == null || suela.getPrecio().equals(0) || 
        suela.getPrecio() <= 0 || suela.getPrecio() >= 500) {
            errors.rejectValue("precio", null, "No puede ser nulo, ni menor o igual a cero, ni mayor a 500");
        }

        if (suela.getPorciento() == null || suela.getPorciento() < 0 || suela.getPorciento() > 99) {
            errors.rejectValue("porciento", null, "No puede ser nulo ni menor a cero, ni mayor a 99");
        }

        if (suela.getTamanio() == null || suela.getTamanio().isBlank()) {
            errors.rejectValue("tamanio", "No pude ser nulo");
        }else{
            Optional<Tamanio> opTam = tamanioService.findByName(suela.getTamanio());
            if (!opTam.isPresent()) {
                errors.rejectValue("tamanio", null, "Tamanio inexistente");
            }
        }

        if (suela.getTipo() == null || suela.getTipo().isBlank()) {
            errors.rejectValue("tipo", null, "No pude ser nulo");
        }else{
            Optional<Tipo> opTipo = tipoService.findByName(suela.getTipo());
            if (!opTipo.isPresent()) {
                errors.rejectValue("tipo", null, "Tipo inexistente");
            }
        }

        if (suela.getColor() == null || suela.getColor().isBlank()) {
            errors.rejectValue("color", null, "No pude ser nulo");
        }else{
            Optional<Color> opColor = colorService.findByName(suela.getColor());
            if (!opColor.isPresent()) {
                errors.rejectValue("color", "Color inexistente");
            }
        }

        if (suela.getTallas() == null) {
            errors.rejectValue("tallas",null, "No puede ser nulo!");
        } else {
            for (String talla : suela.getTallas()) {

                if (talla.isBlank()) {
                    errors.rejectValue("tallas", null, "No puede ser nulo ni vacio");
                }else {
                    Optional<Talla> opTalla = tallaService.findByName(talla);
                    if (!opTalla.isPresent()) {
                        errors.rejectValue("tallas", null, "Tallas inexistentes");
                    }
                }
            }
        }

        if (suela.getCantidad().length == 0 || suela.getCantidad() == null) {
            errors.rejectValue("cantidad", null, "No puede ser nulo!");
        }

        long maxFileSize = 5 * 1024 * 1024;
        if (suela.getFiles().isEmpty() || suela.getFiles() == null) {
            errors.rejectValue("files", null, "El campo no puede quedar vacio, requeridas 3 imagenes");
        } else if (suela.getFiles().size() < 3 || suela.getFiles().size() > 3) {
            errors.rejectValue("files", null, "Requeridas tres imagenes para el articulo");
        } else {
            for (MultipartFile file : suela.getFiles()) {
                if (file.getSize() > maxFileSize) {
                    errors.rejectValue("files", null, "El tamaño del archivo no pude ser mayor a 5Mb o esta vacio");
                }
                if (!file.getOriginalFilename().endsWith(".jpg") &&
                        !file.getOriginalFilename().endsWith(".jpeg") &&
                        !file.getOriginalFilename().endsWith(".png")) {
                    errors.rejectValue("files", null, "Solo permitidos archivos JPG, JPEG, PNG ");
                }

            }

        }
    }

}
