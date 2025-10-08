package com.pruebas.asociaciones.springboot_jpa_relaciones.models.supersclass;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "productos")
public abstract class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int precio;

    private String sku;

    private String linea;

    private boolean rebaja;

    private boolean disponible;

    private int porciento;

    public Producto() {
    }

    public Producto(String name, int precio, String sku, String linea, boolean rebaja, boolean disponible, int porciento) {
        this.name = name;
        this.precio = precio;
        this.sku = sku;
        this.linea = linea;
        this.rebaja = rebaja;
        this.disponible = disponible;
        this.porciento = porciento;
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

    public int getPrecio() {
        return precio;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public void setPrecio(int precio) {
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

    public int getPorciento() {
        return porciento;
    }

    public void setPorciento(int porciento) {
        this.porciento = porciento;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + precio;
        result = prime * result + ((sku == null) ? 0 : sku.hashCode());
        result = prime * result + ((linea == null) ? 0 : linea.hashCode());
        result = prime * result + (rebaja ? 1231 : 1237);
        result = prime * result + (disponible ? 1231 : 1237);
        result = prime * result + porciento;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Producto other = (Producto) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (precio != other.precio)
            return false;
        if (sku == null) {
            if (other.sku != null)
                return false;
        } else if (!sku.equals(other.sku))
            return false;
        if (linea == null) {
            if (other.linea != null)
                return false;
        } else if (!linea.equals(other.linea))
            return false;
        if (rebaja != other.rebaja)
            return false;
        if (disponible != other.disponible)
            return false;
        if (porciento != other.porciento)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Producto {id=" + id +
                ", name=" + name +
                ", precio=" + precio +
                ", sku=" + sku +
                ", linea=" + linea +
                ", rebaja=" + rebaja +
                ", disponible=" + disponible +
                ", porciento=" + porciento +
                "}";
    }
}
