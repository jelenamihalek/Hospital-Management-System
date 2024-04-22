package rva.controllers;

import java.net.URI;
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

import rva.models.Bolnica;
import rva.services.BolnicaService;

//anotacija stavljena 
//browser ima bezbednosni domen/=> cross origin se stavlja da bismo zaobisli zabranu
//frontend salje zahteve, kontroler u bekendu prihvata zahtev i ibradjuje putem kontrolera i salje http odgovor
//mapira se u json objekat i salje se na frontend
@CrossOrigin
@RestController
public class BolnicaController {
	
	@Autowired
	private BolnicaService service;
	
	@GetMapping("/bolnica")//ovo je skraceno
//	@RequestMapping (method=RequestMethod.GET,path="/bolnica")
	
	public List<Bolnica>getAllBolnice(){
		return service.getAll();
	}
	
	@GetMapping("/bolnica/id/{id}")
	public ResponseEntity<?>getBolnicaById(@PathVariable int id){
		Optional<Bolnica>bolnica=service.findById(id);
		if(bolnica.isPresent()) {
			return ResponseEntity.ok(bolnica.get());
		}
		return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist!");
	}
	
	
	@GetMapping("/bolnica/budzet/{budzet}")
	public ResponseEntity<?>getBolnicaByBudzet(@PathVariable double budzet){
		List<Bolnica>bolnice=service.getBolniceByBudzet(budzet);
		if(bolnice.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested budzet: "+budzet+" does not exist!");
			
		}
		return ResponseEntity.ok(bolnice);
		
	}
	
	
	@GetMapping("/bolnica/naziv/{naziv}")
	public ResponseEntity<?>getBolnicaByNaziv(@PathVariable String naziv){
		List<Bolnica>bolnice=service.getBolniceByNaziv(naziv);
		if(bolnice.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested naziv: "+naziv+" does not exist!");
			
		}
		return ResponseEntity.ok(bolnice);
		
	}
	
	@GetMapping("/bolnica/adresa/{adresa}")
	public ResponseEntity<?>getBolnicaByAdresa(@PathVariable String adresa){
		List<Bolnica>bolnice=service.getBolnicaByAdresa(adresa);
		if(bolnice.isEmpty()) {
			return ResponseEntity.status(404).body("Resource with requested adresa: "+adresa+" does not exist!");
			
		}
		return ResponseEntity.ok(bolnice);
		
	}
	
	@PostMapping("/bolnica")
	public ResponseEntity<?>createBolnica(@RequestBody Bolnica bolnica){
		
			if(service.existsById(bolnica.getId())){
				return ResponseEntity.status(409).body("Resource already exists");
			}
			Bolnica savedBolnica=service.create(bolnica);
			URI uri=URI.create("/bolnica/id/"+savedBolnica.getId());
			return ResponseEntity.created(uri).body(savedBolnica);
		
	}
	
	@PutMapping("/bolnica/id/{id}")
	public ResponseEntity<?>updateBolnica(@RequestBody Bolnica bolnica,@PathVariable int id){
		
	Optional<Bolnica>updatedBolnica=service.update(bolnica, id);
	if(updatedBolnica.isPresent()) {
		return ResponseEntity.ok(updatedBolnica.get());
	
	}
	return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist and it can not be updated!");
	
}
	
	@DeleteMapping("/bolnica/id/{id}")
	public ResponseEntity<?>deleteBolnica(@PathVariable int id){
		
	if(service.existsById(id)){
		service.delete(id);
		return ResponseEntity.status(200).body("Resource with ID: "+id+" has been deleted");

	}
	return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist and it can not be deleted!");
	
}

}
