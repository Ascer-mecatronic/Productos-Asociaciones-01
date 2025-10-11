package com.pruebas.asociaciones.springboot_jpa_relaciones.helpers;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ImgMethodBeanConfig {

    @Bean
    ImagesMethod imagesMethodImpl(){
        return new ImagesMetodImpl();
    }
}
