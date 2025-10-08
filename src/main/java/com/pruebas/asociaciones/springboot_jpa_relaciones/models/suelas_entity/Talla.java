package com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tallas")
public class Talla {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @JsonIgnoreProperties({ "tallas", "handler", "hibernateLazyInitializer" })
    @ManyToMany(mappedBy = "tallas")
    private List<Suela> suelas;

    public Talla() {
        this.suelas = new ArrayList<>();
    }

    public Talla(String name) {
        this();
        this.name = name;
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

    public List<Suela> getSuelas() {
        return suelas;
    }

    public void setSuelas(List<Suela> suelas) {
        this.suelas = suelas;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((suelas == null) ? 0 : suelas.hashCode());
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
        Talla other = (Talla) obj;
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
        if (suelas == null) {
            if (other.suelas != null)
                return false;
        } else if (!suelas.equals(other.suelas))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Talla [id=" + id + ", name=" + name + "]";
    }
}
