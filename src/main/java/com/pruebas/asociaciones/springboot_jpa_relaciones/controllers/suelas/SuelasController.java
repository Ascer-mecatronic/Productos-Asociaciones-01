package com.pruebas.asociaciones.springboot_jpa_relaciones.controllers.suelas;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.dto.ListAttributesSuelasDto;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.ListAttributesSuelasService;
import com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service.SuelasService;
import com.pruebas.asociaciones.springboot_jpa_relaciones.validation.SuelaValidation;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/suelas")
@CrossOrigin(originPatterns = "*")
public class SuelasController {

    @Autowired
    private SuelasService suelasService;

    @Autowired
    private SuelaValidation validation;

    @Autowired
    private ListAttributesSuelasService listService;

    @GetMapping
    public List<Suela> list(){
        return suelasService.findAll();
    }

    @GetMapping("/attributes/list")
    public ResponseEntity<ListAttributesSuelasDto> listAttributes(){
        return ResponseEntity.ok(listService.getListAttributes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {
        Optional<Suela> opSuela = suelasService.findById(id);
        if (opSuela.isPresent()) {
            return ResponseEntity.ok(opSuela.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(path = "/create", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<?> create(@Valid @ModelAttribute SuelaRequest suela, BindingResult result){
        validation.validate(suela, result);
        if (result.hasErrors()) {
            return validation(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(suelasService.save(suela));
    }

    @PutMapping(path = "/update", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<?>update(@Valid @ModelAttribute SuelaRequest suela, BindingResult result){
        validation.validate(suela, result);
        if (result.hasErrors()) {
            return validation(result);
        }
        Optional<Suela> opSuela = suelasService.update(suela);
        if (opSuela.isPresent()) {
            return ResponseEntity.ok(opSuela.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?>remove(@PathVariable Long id){
        Optional<Suela> opSuela = suelasService.delete(id);
        if (opSuela.isPresent()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();
        result.getFieldErrors().forEach(err -> {
            errors.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

}
