package com.pruebas.asociaciones.springboot_jpa_relaciones;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootJpaRelacionesApplication implements CommandLineRunner{

	//@Autowired
	//private TallaRepository tallaRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaRelacionesApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		//manyToMany();
	}

	/*@Transactional
	public void manyToMany(){
		
		List<String> tallasString = new ArrayList<>();
		List<Talla> tallasBd = new ArrayList<>();
		List<StockSuelasDto> cantidadDto = new ArrayList<>();
		List<StockSuelas> cantidadBd = new ArrayList<>();
		String sku1 = "X1234fgersa5";
		String sku2 = "ccCCgvrfrtjthy";
		tallasString.add("ch");
		tallasString.add("md");
		cantidadDto.add(new StockSuelasDto("ch", sku1, 45));
		cantidadDto.add(new StockSuelasDto("md", sku2, 75));

		tallasString.forEach(t->{
			Optional<Talla> opTalla = tallaRepository.findByName(t);
			opTalla.ifPresent(tallasBd::add);
		});

		cantidadDto.forEach(cant -> {
			Optional<Talla> opTalla = tallaRepository.findByName(cant.getName());
			if (opTalla.isPresent()) {
				cantidadBd.add(new StockSuelas(cant.getSku(), cant.getTotal(), cant.getName()));
			}
		});*/
		//Suela suela = new Suela("okusi", 15, true, true, 10, tallasBd, cantidadBd);
		//Suela suelaSave = suelaRepository.save(suela);
		//System.out.println(suelaSave);

	//}
	
	/*@Transactional(readOnly = true)
	public void findSuelaById(){
		
		Optional<Suela> opSuela = suelaRepository.findOneWithTallas("okus");
		if (opSuela.isPresent()) {
			System.out.println("ENCONUNTERS------->" + opSuela.get());
		}else{
			System.out.println("notFound-ERROR-404");
		}
	}*/

}
