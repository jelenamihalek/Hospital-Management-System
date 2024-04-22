package rva.controllers;

import java.net.URI;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import rva.models.Dijagnoza;
import rva.models.Odeljenje;
import rva.models.Pacijent;
import rva.services.DijagnozaService;
import rva.services.OdeljenjeService;
import rva.services.PacijentService;

@CrossOrigin
@RestController
public class PacijentController {

	@Autowired
	private PacijentService service;
	
	@Autowired
	private DijagnozaService dijagnozaService;
	
	@Autowired
	private OdeljenjeService odeljenjeService;
	
	@GetMapping("/pacijent")//ovo je skraceno
//	@RequestMapping (method=RequestMethod.GET,path="/bolnica")
	
	public List<Pacijent>getAllPacijenti(){
		return service.getAll();
	}
	
	
	@GetMapping("/pacijent/id/{id}")
	public ResponseEntity<?>getPacijentById(@PathVariable int id){
		Optional<Pacijent>pacijent=service.findById(id);
		if(pacijent.isPresent()) {
			return ResponseEntity.ok(pacijent.get());
		}
		return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist!");
	}
	
	
	
	@GetMapping("/pacijent/zdrOsiguranje/{zdrOsiguranje}")
	public ResponseEntity<?>getPacijentByBudzet(@PathVariable boolean zdrOsiguranje){
		List<Pacijent>pacijenti=service.getByZdrOsiguranje(true);
		if(pacijenti.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested zdrOsiguranje: "+zdrOsiguranje+" does not exist!");
			
		}
		return ResponseEntity.ok(pacijenti);
		
	}
	
	@GetMapping("/pacijent/ime/{ime}")
	public ResponseEntity<?>getPacijentByIme(@PathVariable String ime){
		List<Pacijent>pacijenti=service.getByIme(ime);
		if(pacijenti.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested ime: "+ime+" does not exist!");
			
		}
		return ResponseEntity.ok(pacijenti);
		
	}
	
	@GetMapping("/pacijent/prezime/{prezime}")
	public ResponseEntity<?>getPacijentByPrezime(@PathVariable String prezime){
		List<Pacijent>pacijenti=service.getByPrezime(prezime);
		if(pacijenti.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested prezime: "+prezime+" does not exist!");
			
		}
		return ResponseEntity.ok(pacijenti);
		
	}
	
	@GetMapping("/pacijent/datumRodjenja/{datumRodjenja}")
	public ResponseEntity<?>getPacijentByDatumRodjenja(@PathVariable Date datumrodjenja){
		List<Pacijent>pacijenti=service.getByDatumRodjenja(datumrodjenja);
		if(pacijenti.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested datumrodjenja: "+datumrodjenja+" does not exist!");
			
		}
		return ResponseEntity.ok(pacijenti);
		
	}
	
	@PostMapping("/pacijent")
	public ResponseEntity<?>createBolnica(@RequestBody Pacijent pacijent){
		
			if(service.existsById(pacijent.getId())){
				return ResponseEntity.status(409).body("Resource already exists");
			}
			Pacijent savedPacijent=service.create(pacijent);
			URI uri=URI.create("/pacijent/id/"+savedPacijent.getId());
			return ResponseEntity.created(uri).body(savedPacijent);
		
	}
	
	@PutMapping("/pacijent/id/{id}")
	public ResponseEntity<?>updateBolnica(@RequestBody Pacijent pacijent,@PathVariable int id){
		
	Optional<Pacijent>updatedPacijent=service.update(pacijent, id);
	if(updatedPacijent.isPresent()) {
		return ResponseEntity.ok(updatedPacijent.get());
	
	}
	return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist and it can not be updated!");
	
}
	
	@DeleteMapping("/pacijent/id/{id}")
	public ResponseEntity<?>deleteBolnica(@PathVariable int id){
		
	if(service.existsById(id)){
		service.delete(id);
		return ResponseEntity.status(200).body("Resource with ID: "+id+" has been deleted");

	}
	return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist and it can not be deleted!");
	
}
	
	
	
	
	@GetMapping("/pacijent/dijagnoza/{foreignKey}")
	public ResponseEntity<?>getPacijentByDijagnoza(@PathVariable int foreignKey){
		
		Optional<Dijagnoza>dijagnoza=dijagnozaService.findById(foreignKey);
		
		if(dijagnoza.isPresent()) {
		
		List<Pacijent> pacijent=service.getByForeignKeyDijagnoza(dijagnoza.get());
		if(pacijent.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with foreign key : "+foreignKey+" does not exist!");
			
		}
		return ResponseEntity.ok(pacijent);
		}
		return ResponseEntity.status(400).body("Invalid foreign key");
		
	}
	
	@GetMapping("/pacijent/odeljenje/{foreignKey}")
	public ResponseEntity<?>getPacijentByOdeljenje(@PathVariable int foreignKey){
		
		Optional<Odeljenje>odeljenje=odeljenjeService.findById(foreignKey);
		
		if(odeljenje.isPresent()) {
		
		List<Pacijent> pacijent=service.getByForeignKeyOdeljenje(odeljenje.get());
		if(pacijent.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with foreign key : "+foreignKey+" does not exist!");
			
		}
		return ResponseEntity.ok(pacijent);
		}
		return ResponseEntity.status(400).body("Invalid foreign key");
		
	}
	

}
