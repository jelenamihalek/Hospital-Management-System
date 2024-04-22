package rva.integrationTests;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import rva.models.Pacijent;

@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PacijentControllerIntegrationTests {

	@Autowired
	TestRestTemplate template;
	
	
	void createHighestId() {
		ResponseEntity<List<Pacijent>> response=template.exchange("/pacijent", HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		ArrayList<Pacijent>list=(ArrayList<Pacijent>) response.getBody();
		for(int i=0;i<list.size();i++) {
			if(highestId<=list.get(i).getId()) {
				highestId=list.get(i).getId()+1;
			}
		}
	}
	
	void getHighestId() {
		createHighestId();
		highestId--;
	}
	
	int highestId;
	
	@Test
	@Order(1)
	void testGetAllPacijenti() {
		ResponseEntity<List<Pacijent>> response=template.exchange("/pacijent", HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertTrue(!pacijenti.isEmpty());
	}
	
	

	@Test
	@Order(2)
	void testGetPacijentById() {
		int id =1;
		ResponseEntity<Pacijent>response=template.exchange("/pacijent/id/"+id , HttpMethod.GET,
				null,Pacijent.class);
		
		int statusCode=response.getStatusCode().value();
		
		assertEquals(200,statusCode);
		assertNotNull(response.getBody());
		assertEquals(id,response.getBody().getId());
	}
	
	@Test
	@Order(3)
	void testGetPacijentByIme() {
		String ime ="ena";
		ResponseEntity<List<Pacijent>>response=template.exchange("/pacijent/ime/"+ime , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(pacijenti.get(0));
		for(Pacijent p:pacijenti) {
		assertTrue(p.getIme().contains(ime));
		}
	}
	
	@Test
	@Order(4)
	void testCreatePacijent() {
		Pacijent pacijent=new Pacijent();
		pacijent.setIme("Post ime");
		pacijent.setPrezime("Post prezime");
		//pacijent.setDatumRodjenja(new Date(2022,03,03));
		
		HttpEntity<Pacijent> entity=new HttpEntity<Pacijent>(pacijent);
		createHighestId();
		
		ResponseEntity<Pacijent>response=template.exchange("/pacijent",HttpMethod.POST,
				entity,Pacijent.class);
	
		assertEquals(201,response.getStatusCode().value());
		assertEquals("/pacijent/id/"+highestId,response.getHeaders().getLocation().getPath());
		
		assertEquals(pacijent.getIme(),response.getBody().getIme());
		assertEquals(pacijent.getPrezime(),response.getBody().getPrezime());
	}
	
	@Test
	@Order(5)
	void testUpdatePacijent() {
		Pacijent pacijent=new Pacijent();
		pacijent.setIme("put ime");
		pacijent.setPrezime("put prezime");
		//pacijent.setDatumRodjenja(new Date(2022,03,03));
		
		HttpEntity<Pacijent> entity=new HttpEntity<Pacijent>(pacijent);
		getHighestId();
		
		ResponseEntity<Pacijent>response=template.exchange("/pacijent/id/"+highestId,HttpMethod.PUT,
				entity,Pacijent.class);
	
		assertEquals(200,response.getStatusCode().value());
		
		assertEquals(pacijent.getIme(),response.getBody().getIme());
		assertEquals(pacijent.getPrezime(),response.getBody().getPrezime());
	}
	
	@Test
	@Order(6)
	void testDeletePacijent() {
		getHighestId();
		ResponseEntity<String>response=template.exchange("/pacijent/id/"+highestId,HttpMethod.DELETE,
				null,String.class);
		assertEquals(200,response.getStatusCode().value());
		assertTrue(response.getBody().contains("has been deleted"));
	}
	
	@Test
	@Order(7)
	void testGetPacijentByPrezime() {
		String prezime ="ovic";
		ResponseEntity<List<Pacijent>>response=template.exchange("/pacijent/prezime/"+prezime , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(pacijenti.get(0));
		for(Pacijent p:pacijenti) {
		assertTrue(p.getPrezime().contains(prezime));
		}
	}
	
	///DA LI MOZE OVAKO?
	/*@Test
	@Order(8)
	void testGetPacijentByDatumRodjenja() {
		LocalDate datum = LocalDate.now();
		 Date datumZaTestiranje = java.sql.Date.valueOf(datum);
		ResponseEntity<List<Pacijent>>response=template.exchange("/pacijent/datumRodjenja/"+datumZaTestiranje , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(pacijenti.get(0));
		for(Pacijent p:pacijenti) {
			 assertTrue(p.getDatumRodjenja().before(datumZaTestiranje));
		}
	}*/
	
	@Test
	@Order(9)
	void testGetPacijentByDijagnoza() {
		int foreignKey=1;
		ResponseEntity<List<Pacijent>>response=template.exchange("/pacijent/dijagnoza/"+foreignKey , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(pacijenti.get(0));
		for(Pacijent p:pacijenti) {
		assertTrue(p.getDijagnoza().getId()==foreignKey);
		}
	}
	
	@Test
	@Order(10)
	void testGetPacijentByOdeljenje() {
	
		int foreignKey=1;
		ResponseEntity<List<Pacijent>>response=template.exchange("/pacijent/odeljenje/"+foreignKey , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(pacijenti.get(0));
		for(Pacijent p:pacijenti) {
		assertTrue(p.getOdeljenje().getId()==foreignKey);
		}
	}
	
	@Test
	@Order(11)
	void testGetPacijentByZdrOsiguranje() {
	
		boolean vrednost=true;
		ResponseEntity<List<Pacijent>>response=template.exchange("/pacijent/zdrOsiguranje/"+vrednost , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Pacijent>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Pacijent>pacijenti=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(pacijenti.get(0));
		for(Pacijent p:pacijenti) {
		assertTrue(p.isZdrOsiguranje());
		}
	}
	

}
