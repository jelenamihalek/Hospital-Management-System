package rva.models;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Dijagnoza implements Serializable {
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@SequenceGenerator(name = "DIJAGNOZA_SEQ_GEN",sequenceName = "DIJAGNOZA_SEQ",allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "DIJAGNOZA_SEQ_GEN")
	private int id;
	private String naziv;
	private String adresa;
	private String oznaka;
	
	@OneToMany(mappedBy = "dijagnoza")
	private  List<Pacijent>pacijenti;
	
	
	
	public Dijagnoza() {
	
	}



	public Dijagnoza(int id, String naziv, String adresa, String oznaka) {
		this.id = id;
		this.naziv = naziv;
		this.adresa = adresa;
		this.oznaka = oznaka;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getNaziv() {
		return naziv;
	}



	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}



	public String getAdresa() {
		return adresa;
	}



	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}



	public String getOznaka() {
		return oznaka;
	}



	public void setOznaka(String oznaka) {
		this.oznaka = oznaka;
	}
	
	
	
	

}
