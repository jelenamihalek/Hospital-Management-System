package rva.services;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import rva.models.Dijagnoza;
import rva.models.Odeljenje;
import rva.models.Pacijent;

@Service
public interface PacijentService extends CrudService<Pacijent> {

	List<Pacijent> getByZdrOsiguranje(boolean zdrOsiguranje);
	List<Pacijent> getByIme(String ime);
	List<Pacijent> getByPrezime(String prezime);
	List<Pacijent> getByDatumRodjenja(Date datum);
	List<Pacijent>getByForeignKeyOdeljenje(Odeljenje odeljenje);
	List<Pacijent>getByForeignKeyDijagnoza(Dijagnoza dijagnoza);
}
