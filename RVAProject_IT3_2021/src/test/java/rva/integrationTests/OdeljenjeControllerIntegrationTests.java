package rva.integrationTests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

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

import rva.models.Bolnica;
import rva.models.Odeljenje;

@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OdeljenjeControllerIntegrationTests {

	@Autowired
	TestRestTemplate template;
	
	
	void createHighestId() {
		ResponseEntity<List<Odeljenje>> response=template.exchange("/odeljenje", HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Odeljenje>>() {});
		
		ArrayList<Odeljenje>list=(ArrayList<Odeljenje>) response.getBody();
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
	void testGetAllOdeljenja() {
		ResponseEntity<List<Odeljenje>> response=template.exchange("/odeljenje", HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Odeljenje>>() {});
		
		int statusCode=response.getStatusCode().value();
		List<Odeljenje>odeljenja=response.getBody();
		
		assertEquals(200,statusCode);
		assertTrue(!odeljenja.isEmpty());
	}
	
	

	@Test
	@Order(2)
	void testGetOdeljenjeById() {
		int id =1;
		ResponseEntity<Odeljenje>response=template.exchange("/odeljenje/id/"+id , HttpMethod.GET,
				null,Odeljenje.class);
		
		int statusCode=response.getStatusCode().value();
		
		assertEquals(200,statusCode);
		assertNotNull(response.getBody());
		assertEquals(id,response.getBody().getId());
	}
	
	@Test
	@Order(3)
	void testGetOdeljenjeByNaziv() {
		String naziv ="Patologija";
		ResponseEntity<List<Odeljenje>>response=template.exchange("/odeljenje/naziv/"+naziv , HttpMethod.GET,
				null,new ParameterizedTypeReference<List<Odeljenje>>() {});
		
		int statusCode=response.getStatusCode().value();
		
	
		List<Odeljenje>odeljenja=response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(odeljenja.get(0));
		for(Odeljenje o:odeljenja) {
		//	assertTrue(o.getNaziv()>naziv);
		}
	}
	
	@Test
	@Order(4)
	void testCreateBolnica() {
		Bolnica bolnica=new Bolnica();
		bolnica.setNaziv("Post naziv");
		bolnica.setAdresa("Post adresa");
		bolnica.setBudzet(200000);
		
		HttpEntity<Bolnica> entity=new HttpEntity<Bolnica>(bolnica);
		createHighestId();
		
		ResponseEntity<Bolnica>response=template.exchange("/bolnica",HttpMethod.POST,
				entity,Bolnica.class);
		
		assertEquals(201,response.getStatusCode().value());
		assertEquals("/bolnica/id/"+highestId,response.getHeaders().getLocation().getPath());
		
		assertEquals(bolnica.getNaziv(),response.getBody().getNaziv());
		assertEquals(bolnica.getAdresa(),response.getBody().getAdresa());
		assertEquals(bolnica.getBudzet(),response.getBody().getBudzet());
	}
	
	@Test
	@Order(5)
	void testUpdateBolnica() {
		Bolnica bolnica=new Bolnica();
		bolnica.setNaziv("put naziv");
		bolnica.setAdresa("put adresa");
		bolnica.setBudzet(200000);
		
		HttpEntity<Bolnica> entity=new HttpEntity<Bolnica>(bolnica);
		getHighestId();
		
		ResponseEntity<Bolnica>response=template.exchange("/bolnica/id/"+highestId,HttpMethod.PUT,
				entity,Bolnica.class);
		
		assertEquals(200,response.getStatusCode().value());
		
		assertEquals(bolnica.getNaziv(),response.getBody().getNaziv());
		assertEquals(bolnica.getAdresa(),response.getBody().getAdresa());
		assertEquals(bolnica.getBudzet(),response.getBody().getBudzet());
	
	}
	
	@Test
	@Order(6)
	void testDeleteBolnica() {
		getHighestId();
		ResponseEntity<String>response=template.exchange("/bolnica/id/"+highestId,HttpMethod.DELETE,
				null,String.class);
		assertEquals(200,response.getStatusCode().value());
		assertTrue(response.getBody().contains("has been deleted"));
	}
	
	

}
