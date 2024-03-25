package rva.services;

import java.util.List;

import org.springframework.stereotype.Service;

import rva.models.Bolnica;

@Service
public interface BolnicaService extends CrudService<Bolnica> {

	List<Bolnica>getBolniceByBudzet(double budzet);
	List<Bolnica>getBolniceByNaziv(String naziv);
	List<Bolnica> getBolnicaByAdresa(String adresa);
}
