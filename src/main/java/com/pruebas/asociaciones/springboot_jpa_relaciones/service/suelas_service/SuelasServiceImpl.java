package com.pruebas.asociaciones.springboot_jpa_relaciones.service.suelas_service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.SuelaRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Color;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.ImagenesSuelas;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.StockSuelas;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Suela;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Talla;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tamanio;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.suelas_entity.Tipo;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.ColorRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.SuelaRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.TallaRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.TamanioRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.suelas_repository.TipoRepository;

@Service
public class SuelasServiceImpl implements SuelasService{

    @Autowired
    private SuelaRepository suelaRepository;
    @Autowired
    private ImagenesSuelasService imgService;
    @Autowired
    private TallaRepository tallaRepository;
    @Autowired
    private TipoRepository tipoRepository;
    @Autowired
    private TamanioRepository tamanioRepository;
    @Autowired
    private ColorRepository colorRepository;

    private static final String LINEA = "SUELAS";

    @Override
    @Transactional(readOnly = true)
    public List<Suela> findAll() {
        return (List<Suela>) suelaRepository.findAll();
    }

    /*@Override
    @Transactional(readOnly = true)
    public boolean existByName(String name) {
       return suelaRepository.existByName(name);
    }*/

    @Override
    @Transactional(readOnly = true)
    public Optional<Suela> findById(Long id) {
        return suelaRepository.findById(id);
    }

    @Override
    @Transactional
    public Suela save(SuelaRequest suelaRequest) {
        List<Talla> tallaSuelas = new ArrayList<>();
        String sku = LINEA + UUID.randomUUID().toString();
        Suela suelaBd = new Suela();
        suelaBd.setName(suelaRequest.getName());
        suelaBd.setLinea(LINEA);
        suelaBd.setSku(sku);
        suelaBd.setPrecio(suelaRequest.getPrecio());
        suelaBd.setRebaja(suelaRequest.isRebaja());
        suelaBd.setDisponible(suelaRequest.isDisponible());
        suelaBd.setPorciento(suelaRequest.getPorciento());
        imgService.saveImgSuelas(suelaRequest).forEach(suelaBd.getImagenesSuelas()::add);

        suelaRequest.getListStockDto().forEach(s -> {
            Optional<Talla> opTalla = tallaRepository.findByName(s.getName());
            if (opTalla.isPresent()) {
                suelaBd.getStockSuelas().add(new StockSuelas(sku, s.getTotal(), s.getName()));
            }
        });

        suelaRequest.getTallaList().forEach(talla -> {
            Optional<Talla> opTalla = tallaRepository.findByName(talla);
            opTalla.ifPresent(tallaSuelas::add);
        });
        suelaBd.setTallas(tallaSuelas);

        Optional<Tipo> opTipo = tipoRepository.findByName(suelaRequest.getTipo());
        opTipo.ifPresent(suelaBd::setTipo);

        Optional<Tamanio> opTamanio = tamanioRepository.findByName(suelaRequest.getTamanio());
        opTamanio.ifPresent(suelaBd::setTamanio);

        Optional<Color> opColor = colorRepository.findByName(suelaRequest.getColor());
        opColor.ifPresent(suelaBd::setColor);

        Suela suelaPersist = suelaRepository.save(suelaBd);
        imgService.garbageImgSuelas();

        return suelaPersist;
    }

    @Override
    @Transactional
    public Optional<Suela> update(SuelaRequest suelaRequest) {

        List<ImagenesSuelas> imgDeleteList = new ArrayList<>();
        List<StockSuelas> stockDeleteList = new ArrayList<>();
        List<Talla> tallaList = new ArrayList<>();

        Optional<Suela> opSuela = suelaRepository.findById(suelaRequest.getId());
        opSuela.ifPresent(suela -> {
            suela.setName(suelaRequest.getName());
            suela.setPrecio(suelaRequest.getPrecio());
            suela.setRebaja(suelaRequest.isRebaja());
            suela.setDisponible(suelaRequest.isDisponible());
            suela.setPorciento(suelaRequest.getPorciento());
            suela.getImagenesSuelas().forEach(imgDeleteList::add);
            imgService.saveImgSuelas(suelaRequest).forEach(suela.getImagenesSuelas()::add);
            imgDeleteList.forEach(suela.getImagenesSuelas()::remove);

            suela.getStockSuelas().forEach(stockDeleteList::add);
            suelaRequest.getListStockDto().forEach(stock -> {
                Optional<Talla> opTalla =  tallaRepository.findByName(stock.getName());
                if (opTalla.isPresent()) {
                    suela.getStockSuelas().add(new StockSuelas(suela.getSku(), stock.getTotal(), stock.getName()));
                }
            });
            stockDeleteList.forEach(suela.getStockSuelas()::remove);

            suelaRequest.getTallaList().forEach(talla -> {
                Optional<Talla> opTalla = tallaRepository.findByName(talla);
                opTalla.ifPresent(tallaList::add);
            });
            suela.setTallas(tallaList);

            Optional<Tipo> opTipo = tipoRepository.findByName(suelaRequest.getTipo());
            opTipo.ifPresent(suela::setTipo);

            Optional<Tamanio> opTamanio = tamanioRepository.findByName(suelaRequest.getTamanio());
            opTamanio.ifPresent(suela::setTamanio);

            Optional<Color> opColor = colorRepository.findByName(suelaRequest.getColor());
            opColor.ifPresent(suela::setColor);

            suelaRepository.save(suela);
            imgService.garbageImgSuelas();
        });
        return opSuela;
    }

    @Override
    @Transactional
    public Optional<Suela> delete(Long id) {
        Optional<Suela> opSuela = suelaRepository.findById(id);
        opSuela.ifPresent(s -> {
            suelaRepository.delete(s);
            imgService.garbageImgSuelas();
        });
        return opSuela;
    }

}
