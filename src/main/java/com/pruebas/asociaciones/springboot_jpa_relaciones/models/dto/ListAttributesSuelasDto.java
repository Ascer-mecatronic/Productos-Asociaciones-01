package com.pruebas.asociaciones.springboot_jpa_relaciones.models.dto;

import java.util.ArrayList;
import java.util.List;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Color;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Talla;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tamanio;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tipo;

public class ListAttributesSuelasDto {

    private List<Talla> tallas;

    private List<Tipo> tipos;

    private List<Tamanio> tamanios;

    private List<Color> colores;

    public ListAttributesSuelasDto() {
        this.tallas = new ArrayList<>();
        this.colores =  new ArrayList<>();
        this.tamanios = new ArrayList<>();
        this.tipos = new ArrayList<>();
    }

    public ListAttributesSuelasDto(List<Talla> tallas, List<Tipo> tipos, List<Tamanio> tamanios, List<Color> colores) {
        this.tallas = tallas;
        this.tipos = tipos;
        this.tamanios = tamanios;
        this.colores = colores;
    }

    public List<Talla> getTallas() {
        return tallas;
    }

    public void setTallas(List<Talla> tallas) {
        this.tallas = tallas;
    }

    public List<Tipo> getTipos() {
        return tipos;
    }

    public void setTipos(List<Tipo> tipos) {
        this.tipos = tipos;
    }

    public List<Tamanio> getTamanios() {
        return tamanios;
    }

    public void setTamanios(List<Tamanio> tamanios) {
        this.tamanios = tamanios;
    }

    public List<Color> getColores() {
        return colores;
    }

    public void setColores(List<Color> colores) {
        this.colores = colores;
    }
}
