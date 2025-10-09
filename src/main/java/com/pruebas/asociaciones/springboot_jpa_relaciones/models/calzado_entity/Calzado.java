package com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity;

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
@Table(name = "calzado")
public class Calzado extends Producto{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @PrimaryKeyJoinColumn
    private Long id;

    @JsonIgnoreProperties({ "calzados", "handler", "hibernateLazyInitializer" })
    @ManyToMany
    @JoinTable(name = "calzados_talla_calzado", joinColumns = @JoinColumn(name = "calzado_id"), 
    inverseJoinColumns = @JoinColumn(name = "talla_calzado_id"), 
    uniqueConstraints = {@UniqueConstraint(columnNames = { "calzado_id", "talla_calzado_id" }) })
    private List<TallaCalzado> tallaCalzados;

    @JsonIgnoreProperties({ "calzados", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "categoria_calzado_id")
    private CategoriaCalzado categoriaCalzado;

    @JsonIgnoreProperties({ "calzados", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "altura_calzado_id")
    private AlturaCalzado alturaCalzado;

    @JsonIgnoreProperties({ "calzados", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "color_calzado_id")
    private ColorCalzado colorCalzado;

    @JsonIgnoreProperties({ "calzados", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "coleccion_calzado_id")
    private ColeccionCalzado coleccionCalzado;

    @JsonIgnoreProperties({ "calzados", "handler", "hibernateLazyInitializer" })
    @ManyToOne
    @JoinColumn(name = "material_calzado_id")
    private MaterialCalzado materialCalzado;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
        name = "calzados_stock_calzado", joinColumns = @JoinColumn(name = "calzado_id"), 
        inverseJoinColumns = @JoinColumn(name = "stock_calzado_id"), 
        uniqueConstraints = @UniqueConstraint(columnNames = {"stock_calzado_id" }))
    private List<StockCalzado> stockCalzados;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
        name = "calzados_imagenes_calzado", joinColumns = @JoinColumn(name = "calzado_id"), 
        inverseJoinColumns = @JoinColumn(name = "imagenes_calzado_id"), 
        uniqueConstraints = @UniqueConstraint(columnNames = {"imagenes_calzado_id" }))
    private List<ImagenesCalzado> imagenesCalzados;

    public Calzado() {
        this.tallaCalzados = new ArrayList<>();
        this.stockCalzados = new ArrayList<>();
        this.imagenesCalzados = new ArrayList<>();
    }

    public Calzado(String name, int precio, String sku, String linea, boolean rebaja, boolean disponible, int porciento,
            List<TallaCalzado> tallaCalzados, CategoriaCalzado categoriaCalzado, AlturaCalzado alturaCalzado,
            ColorCalzado colorCalzado, ColeccionCalzado coleccionCalzado, MaterialCalzado materialCalzado,
            List<StockCalzado> stockCalzados, List<ImagenesCalzado> imagenesCalzados) {
        super(name, precio, sku, linea, rebaja, disponible, porciento);
        this.tallaCalzados = tallaCalzados;
        this.categoriaCalzado = categoriaCalzado;
        this.alturaCalzado = alturaCalzado;
        this.colorCalzado = colorCalzado;
        this.coleccionCalzado = coleccionCalzado;
        this.materialCalzado = materialCalzado;
        this.stockCalzados = stockCalzados;
        this.imagenesCalzados = imagenesCalzados;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<TallaCalzado> getTallaCalzados() {
        return tallaCalzados;
    }

    public void setTallaCalzados(List<TallaCalzado> tallaCalzados) {
        this.tallaCalzados = tallaCalzados;
    }

    public CategoriaCalzado getCategoriaCalzado() {
        return categoriaCalzado;
    }

    public void setCategoriaCalzado(CategoriaCalzado categoriaCalzado) {
        this.categoriaCalzado = categoriaCalzado;
    }

    public AlturaCalzado getAlturaCalzado() {
        return alturaCalzado;
    }

    public void setAlturaCalzado(AlturaCalzado alturaCalzado) {
        this.alturaCalzado = alturaCalzado;
    }

    public ColorCalzado getColorCalzado() {
        return colorCalzado;
    }

    public void setColorCalzado(ColorCalzado colorCalzado) {
        this.colorCalzado = colorCalzado;
    }

    public ColeccionCalzado getColeccionCalzado() {
        return coleccionCalzado;
    }

    public void setColeccionCalzado(ColeccionCalzado coleccionCalzado) {
        this.coleccionCalzado = coleccionCalzado;
    }

    public MaterialCalzado getMaterialCalzado() {
        return materialCalzado;
    }

    public void setMaterialCalzado(MaterialCalzado materialCalzado) {
        this.materialCalzado = materialCalzado;
    }

    public List<StockCalzado> getStockCalzados() {
        return stockCalzados;
    }

    public void setStockCalzados(List<StockCalzado> stockCalzados) {
        this.stockCalzados = stockCalzados;
    }

    public List<ImagenesCalzado> getImagenesCalzados() {
        return imagenesCalzados;
    }

    public void setImagenesCalzados(List<ImagenesCalzado> imagenesCalzados) {
        this.imagenesCalzados = imagenesCalzados;
    }

    @Override
    public String toString() {
        return "Calzado [id=" + id + ", tallaCalzados=" + tallaCalzados + ", categoriaCalzado=" + categoriaCalzado
                + ", alturaCalzado=" + alturaCalzado + ", colorCalzado=" + colorCalzado + ", coleccionCalzado="
                + coleccionCalzado + ", materialCalzado=" + materialCalzado + ", stockCalzados=" + stockCalzados
                + ", imagenesCalzados=" + imagenesCalzados + "]";
    }

}
