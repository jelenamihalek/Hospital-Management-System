package rva.services;

import java.util.List;

import org.springframework.stereotype.Service;

import rva.models.Dijagnoza;
import rva.models.Odeljenje;
import rva.models.Pacijent;

@Service
public interface PacijentService extends CrudService<Pacijent> {

	List<Pacijent> getByZdrOsiguranje(boolean zdrOsiguranje);
	List<Pacijent>getByForeignKey(Odeljenje odeljenje);
	List<Pacijent>getByForeignKey(Dijagnoza dijagnoza);
}
