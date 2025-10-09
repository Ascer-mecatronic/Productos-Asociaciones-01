package com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "coleccion_calzado")
public class ColeccionCalzado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String name;

    @JsonIgnoreProperties({"coleccionCalzado", "handler", "hibernateLazyInitializer"})
    @OneToMany(mappedBy = "coleccionCalzado")
    private List<Calzado> calzados;

    public ColeccionCalzado() {
        this.calzados = new ArrayList<>();
    }

    public ColeccionCalzado(@NotBlank String name) {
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

    public List<Calzado> getCalzados() {
        return calzados;
    }

    public void setCalzados(List<Calzado> calzados) {
        this.calzados = calzados;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((calzados == null) ? 0 : calzados.hashCode());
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
        ColeccionCalzado other = (ColeccionCalzado) obj;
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
        if (calzados == null) {
            if (other.calzados != null)
                return false;
        } else if (!calzados.equals(other.calzados))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "ColeccionCalzado [id=" + id + ", name=" + name + "]";
    }
    
}
