package com.pruebas.asociaciones.springboot_jpa_relaciones.models.request;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.multipart.MultipartFile;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.dto.CantidadRequestDto;

import jakarta.validation.constraints.Size;

public class SuelaRequest {

    private Long id;

    @Size(min=4, max = 20)
    private String name;

    private Integer precio;

    private boolean rebaja;

    private Integer porciento;

    private boolean disponible;

    private String tipo;
    
    private String tamanio;
    
    private String color;
    
    private List<MultipartFile> files;
    
    private String [] tallas;

    private String [] cantidad;

    public SuelaRequest() {
        this.files = new ArrayList<>();
        this.porciento = 0;
        this.precio = 0;
    }

    public SuelaRequest(Long id, @Size(min = 4, max = 20) String name, boolean rebaja, boolean disponible, String tipo,
            String tamanio, String color, String[] tallas, String[] cantidad) {
        this();
        this.id = id;
        this.name = name;
        this.rebaja = rebaja;
        this.disponible = disponible;
        this.tipo = tipo;
        this.tamanio = tamanio;
        this.color = color;
        this.tallas = tallas;
        this.cantidad = cantidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrecio() {
        return precio;
    }

    public void setPrecio(Integer precio) {
        this.precio = precio;
    }

    public boolean isRebaja() {
        return rebaja;
    }

    public void setRebaja(boolean rebaja) {
        this.rebaja = rebaja;
    }

    public Integer getPorciento() {
        return porciento;
    }

    public void setPorciento(Integer porciento) {
        this.porciento = porciento;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public List<MultipartFile> getFiles() {
        return files;
    }

    public void setFiles(List<MultipartFile> files) {
        this.files = files;
    }

     public List<String> getTallaList() {
        return Arrays.asList(this.getTallas());
    }

    public String[] getTallas() {
        return tallas;
    }

    public void setTallas(String[] tallas) {
        this.tallas = tallas;
    }

    public String[] getCantidad() {
        return cantidad;
    }

    public void setCantidad(String[] cantidad) {
        this.cantidad = cantidad;
    }

    public List<CantidadRequestDto> getListStockDto(){
        List<CantidadRequestDto> stockDto = Arrays.asList(this.getCantidad()).stream().map(c -> 
        new CantidadRequestDto(c.split("\\.")[0], Integer.parseInt(c.split("\\.")[1]))
        ).collect(Collectors.toList());
        return stockDto;
    }

    @Override
    public String toString() {
        return "SuelaRequest [id=" + id + ", name=" + name + ", precio=" + precio + ", rebaja=" + rebaja
                + ", porciento=" + porciento + ", disponible=" + disponible + ", tipo=" + tipo + ", tamanio=" + tamanio
                + ", color=" + color + ", files=" + files + ", tallas=" + Arrays.toString(tallas) + ", cantidad="
                + Arrays.toString(cantidad) + "]";
    }

}
