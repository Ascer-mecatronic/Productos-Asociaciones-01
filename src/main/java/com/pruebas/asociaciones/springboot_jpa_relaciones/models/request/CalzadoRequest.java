package com.pruebas.asociaciones.springboot_jpa_relaciones.models.request;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.multipart.MultipartFile;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.dto.CantidadRequestDto;

import jakarta.validation.constraints.Size;

public class CalzadoRequest {

     private Long id;

    @Size(min=4, max = 20)
    private String name;

    private Integer precio;

    private boolean rebaja;
    
    private boolean disponible;

    private Integer porciento;

    private String linea;

    private String categoria;

    private String altura;

    private String color;

    private String coleccion;

    private String material;

    private List<MultipartFile> files;
    
    private String [] tallas;

    private String [] cantidad;

    public CalzadoRequest() {
        this.files = new ArrayList<>();
        this.precio = 0;
        this.porciento = 0;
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

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Integer getPorciento() {
        return porciento;
    }

    public void setPorciento(Integer porciento) {
        this.porciento = porciento;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getAltura() {
        return altura;
    }

    public void setAltura(String altura) {
        this.altura = altura;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColeccion() {
        return coleccion;
    }

    public void setColeccion(String coleccion) {
        this.coleccion = coleccion;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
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

}
