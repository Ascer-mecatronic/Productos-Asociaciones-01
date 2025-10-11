package com.pruebas.asociaciones.springboot_jpa_relaciones.service.calzado;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.AlturaCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.Calzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.CategoriaCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColeccionCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ColorCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.ImagenesCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.MaterialCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.StockCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.calzado_entity.TallaCalzado;
import com.pruebas.asociaciones.springboot_jpa_relaciones.models.request.CalzadoRequest;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.AlturaCalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.CalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.CategoriaCalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.ColeccionCalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.ColorCalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.MaterialCalzadoRepository;
import com.pruebas.asociaciones.springboot_jpa_relaciones.repository.calzado.TallaCalzadoRepository;

@Service
public class CalzadoServiceImpl implements CalzadoService {

    @Autowired
    private CalzadoRepository calzadoRepository;
    @Autowired
    private AlturaCalzadoRepository alturaRepository;
    @Autowired
    private CategoriaCalzadoRepository categoriaRepository;
    @Autowired
    private ColeccionCalzadoRepository coleccionRepository;
    @Autowired
    private ColorCalzadoRepository colorRepository;
    @Autowired
    private ImgCalzadoService imgService;
    @Autowired
    private MaterialCalzadoRepository materialRepository;
    @Autowired
    private TallaCalzadoRepository tallaRepository;

    private static final String LINEA = "CALZADO";

    @Override
    @Transactional(readOnly = true)
    public List<Calzado> findAll() {
        return (List<Calzado>) calzadoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Calzado> findById(Long id) {
        return calzadoRepository.findById(id);
    }

    @Override
    @Transactional
    public Calzado save(CalzadoRequest calzadoRequest) {
        List<TallaCalzado> tallasCzdo = new ArrayList<>();
        String sku = LINEA + UUID.randomUUID().toString();
        Calzado calzadoBd = new Calzado();
        calzadoBd.setName(calzadoRequest.getName());
        calzadoBd.setLinea(LINEA);
        calzadoBd.setSku(sku);
        calzadoBd.setPrecio(calzadoRequest.getPrecio());
        calzadoBd.setRebaja(calzadoRequest.isRebaja());
        calzadoBd.setDisponible(calzadoRequest.isDisponible());
        calzadoBd.setPorciento(calzadoRequest.getPorciento());
        imgService.saveImage(calzadoRequest).forEach(calzadoBd.getImagenesCalzados()::add);

        calzadoRequest.getListStockDto().forEach(s -> {
            Optional<TallaCalzado> opTalla = tallaRepository.findByName(s.getName());
            if (opTalla.isPresent()) {
                calzadoBd.getStockCalzados().add(new StockCalzado(sku, s.getTotal(), s.getName()));
            }
        });

        calzadoRequest.getTallaList().forEach(t -> {
            Optional<TallaCalzado> opTalla = tallaRepository.findByName(t);
            opTalla.ifPresent(tallasCzdo::add);
        });
        calzadoBd.setTallaCalzados(tallasCzdo);

        Optional<CategoriaCalzado> opCat = categoriaRepository.findByName(calzadoRequest.getCategoria());
        opCat.ifPresent(calzadoBd::setCategoriaCalzado);

        Optional<AlturaCalzado> opAlt = alturaRepository.findByName(calzadoRequest.getAltura());
        opAlt.ifPresent(calzadoBd::setAlturaCalzado);

        Optional<ColorCalzado> opColor = colorRepository.findByName(calzadoRequest.getColor());
        opColor.ifPresent(calzadoBd::setColorCalzado);

        Optional<ColeccionCalzado> opColec = coleccionRepository.findByName(calzadoRequest.getColeccion());
        opColec.ifPresent(calzadoBd::setColeccionCalzado);

        Optional<MaterialCalzado> opMat = materialRepository.findByName(calzadoRequest.getMaterial());
        opMat.ifPresent(calzadoBd::setMaterialCalzado);

        Calzado calzadoPersist = calzadoRepository.save(calzadoBd);
        imgService.garbageImgCalzado();
        return calzadoPersist;
    }

    @Override
    public Optional<Calzado> update(CalzadoRequest calzadoRequest) {
        List<ImagenesCalzado> imgDeleteList = new ArrayList<>();
        List<StockCalzado> stockDeleteList = new ArrayList<>();
        List<TallaCalzado> tallaList = new ArrayList<>();

        Optional<Calzado> opCalzado = calzadoRepository.findById(calzadoRequest.getId());
        opCalzado.ifPresent(calzado -> {
            calzado.setName(calzadoRequest.getName());
            calzado.setPrecio(calzadoRequest.getPrecio());
            calzado.setRebaja(calzadoRequest.isRebaja());
            calzado.setDisponible(calzadoRequest.isDisponible());
            calzado.setPorciento(calzadoRequest.getPorciento());
            calzado.getImagenesCalzados().forEach(imgDeleteList::add);
            imgService.saveImage(calzadoRequest).forEach(calzado.getImagenesCalzados()::add);
            imgDeleteList.forEach(calzado.getImagenesCalzados()::remove);

            calzado.getStockCalzados().forEach(stockDeleteList::add);
            calzadoRequest.getListStockDto().forEach(stock -> {
                Optional<TallaCalzado> opTalla = tallaRepository.findByName(stock.getName());
                if (opTalla.isPresent()) {
                    calzado.getStockCalzados()
                            .add(new StockCalzado(calzado.getSku(), stock.getTotal(), stock.getName()));
                }
            });
            stockDeleteList.forEach(calzado.getStockCalzados()::remove);

            calzadoRequest.getTallaList().forEach(talla -> {
                Optional<TallaCalzado> opTalla = tallaRepository.findByName(talla);
                opTalla.ifPresent(tallaList::add);
            });
            calzado.setTallaCalzados(tallaList);

            Optional<CategoriaCalzado> opCat = categoriaRepository.findByName(calzadoRequest.getCategoria());
            opCat.ifPresent(calzado::setCategoriaCalzado);

            Optional<AlturaCalzado> opAlt = alturaRepository.findByName(calzadoRequest.getAltura());
            opAlt.ifPresent(calzado::setAlturaCalzado);

            Optional<ColorCalzado> opColor = colorRepository.findByName(calzadoRequest.getColor());
            opColor.ifPresent(calzado::setColorCalzado);

            Optional<ColeccionCalzado> opColec = coleccionRepository.findByName(calzadoRequest.getColeccion());
            opColec.ifPresent(calzado::setColeccionCalzado);

            Optional<MaterialCalzado> opMat = materialRepository.findByName(calzadoRequest.getMaterial());
            opMat.ifPresent(calzado::setMaterialCalzado);

            calzadoRepository.save(calzado);
            imgService.garbageImgCalzado();
        });
        return opCalzado;
    }

    @Override
    @Transactional
    public Optional<Calzado> delete(Long id) {
        Optional<Calzado> opCalzado = calzadoRepository.findById(id);
        opCalzado.ifPresent(calzado ->{
            calzadoRepository.delete(calzado);
            imgService.garbageImgCalzado();
        });
        return opCalzado;
    }

}
