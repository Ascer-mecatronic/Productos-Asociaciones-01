package com.pruebas.asociaciones.springboot_jpa_relaciones.repository;

import org.springframework.data.repository.CrudRepository;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.supersclass.Producto;


public interface ProductoRepository extends CrudRepository<Producto,Long>{

}
