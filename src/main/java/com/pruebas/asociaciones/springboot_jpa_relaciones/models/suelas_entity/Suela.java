package com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.supersclass.Producto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "suelas")
public class Suela extends Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @PrimaryKeyJoinColumn
    private Long id;

    @JsonIgnoreProperties({ "suelas", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private Tipo tipo;

    @JsonIgnoreProperties({ "suelas", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "tamanio_id")
    private Tamanio tamanio;

    @JsonIgnoreProperties({ "suelas", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "color_id")
    private Color color;

    @JsonIgnoreProperties({ "suelas", "handler", "hibernateLazyInitializer" })
    @ManyToMany
    @JoinTable(name = "suelas_tallas", joinColumns = @JoinColumn(name = "suela_id"), 
    inverseJoinColumns = @JoinColumn(name = "talla_id"), 
    uniqueConstraints = {@UniqueConstraint(columnNames = { "suela_id", "talla_id" }) })
    private List<Talla> tallas;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
        name = "suelas_stock_su", joinColumns = @JoinColumn(name = "suela_id"), 
        inverseJoinColumns = @JoinColumn(name = "stock_suela_id"), 
        uniqueConstraints = @UniqueConstraint(columnNames = {"stock_suela_id" }))
    private List<StockSuelas> stockSuelas;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
        name = "suelas_imagenes_suelas",
        joinColumns = @JoinColumn(name = "suela_id"),
        inverseJoinColumns = @JoinColumn(name = "imag_suela_id"),
        uniqueConstraints = @UniqueConstraint(columnNames = {"imag_suela_id"}))
    private List<ImagenesSuelas> imagenesSuelas;

    public Suela() {
        this.tallas = new ArrayList<>();
        this.stockSuelas = new ArrayList<>();
        this.imagenesSuelas = new ArrayList<>();
    }

    public Suela(String name, int precio, String sku, String linea, boolean rebaja, boolean disponible, int porciento,
            Tipo tipo, Tamanio tamanio, Color color, List<Talla> tallas, 
            List<StockSuelas> stockSuelas, List<ImagenesSuelas> imagenesSuelas) {
        super(name, precio, sku, linea, rebaja, disponible, porciento);
        this.tipo = tipo;
        this.tamanio = tamanio;
        this.color = color;
        this.tallas = tallas;
        this.stockSuelas = stockSuelas;
        this.imagenesSuelas = imagenesSuelas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Tamanio getTamanio() {
        return tamanio;
    }

    public void setTamanio(Tamanio tamanio) {
        this.tamanio = tamanio;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public List<Talla> getTallas() {
        return tallas;
    }

    public void setTallas(List<Talla> tallas) {
        this.tallas = tallas;
    }

    public List<StockSuelas> getStockSuelas() {
        return stockSuelas;
    }

    public void setStockSuelas(List<StockSuelas> stockSuelas) {
        this.stockSuelas = stockSuelas;
    }

    public List<ImagenesSuelas> getImagenesSuelas() {
        return imagenesSuelas;
    }

    public void setImagenesSuelas(List<ImagenesSuelas> imagenesSuelas) {
        this.imagenesSuelas = imagenesSuelas;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((tipo == null) ? 0 : tipo.hashCode());
        result = prime * result + ((tamanio == null) ? 0 : tamanio.hashCode());
        result = prime * result + ((color == null) ? 0 : color.hashCode());
        result = prime * result + ((tallas == null) ? 0 : tallas.hashCode());
        result = prime * result + ((stockSuelas == null) ? 0 : stockSuelas.hashCode());
        result = prime * result + ((imagenesSuelas == null) ? 0 : imagenesSuelas.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        Suela other = (Suela) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (tipo == null) {
            if (other.tipo != null)
                return false;
        } else if (!tipo.equals(other.tipo))
            return false;
        if (tamanio == null) {
            if (other.tamanio != null)
                return false;
        } else if (!tamanio.equals(other.tamanio))
            return false;
        if (color == null) {
            if (other.color != null)
                return false;
        } else if (!color.equals(other.color))
            return false;
        if (tallas == null) {
            if (other.tallas != null)
                return false;
        } else if (!tallas.equals(other.tallas))
            return false;
        if (stockSuelas == null) {
            if (other.stockSuelas != null)
                return false;
        } else if (!stockSuelas.equals(other.stockSuelas))
            return false;
        if (imagenesSuelas == null) {
            if (other.imagenesSuelas != null)
                return false;
        } else if (!imagenesSuelas.equals(other.imagenesSuelas))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Suela {id=" + id + 
        ", tipo=" + tipo + 
        ", tamanio=" + tamanio + 
        ", color=" + color + 
        ", tallas=" + tallas +
        ", stockSuelas=" + stockSuelas + 
        ", imagenesSuelas=" + imagenesSuelas + "}";
    }
    
}
