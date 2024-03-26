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

import rva.models.Dijagnoza;

@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DijagnozaControllerIntegrationTests {

		@Autowired
		TestRestTemplate template;
		
		void createHighestId() {
			ResponseEntity<List<Dijagnoza>> response=template.exchange("/dijagnoza", HttpMethod.GET,
					null,new ParameterizedTypeReference<List<Dijagnoza>>() {});
			
			ArrayList<Dijagnoza>list=(ArrayList<Dijagnoza>) response.getBody();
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
		void testGetAllDijagnoze() {
			ResponseEntity<List<Dijagnoza>> response=template.exchange("/dijagnoza", HttpMethod.GET,
					null,new ParameterizedTypeReference<List<Dijagnoza>>() {});
			
			int statusCode=response.getStatusCode().value();
			List<Dijagnoza>dijagnoze=response.getBody();
			
			assertEquals(200,statusCode);
			assertTrue(!dijagnoze.isEmpty());
		}
		
		

		@Test
		@Order(2)
		void testGetDijagnozaById() {
			int id =1;
			ResponseEntity<Dijagnoza>response=template.exchange("/dijagnoza/id/"+id , HttpMethod.GET,
					null,Dijagnoza.class);
			
			int statusCode=response.getStatusCode().value();
			
			assertEquals(200,statusCode);
			assertNotNull(response.getBody());
			assertEquals(id,response.getBody().getId());
		}
		
		
		@Test
		@Order(3)
		void testGetDijagnozaByNaziv() {
			String naziv="Tuberkuloza";
			ResponseEntity<List<Dijagnoza>>response=template.exchange("/dijagnoza/naziv/"+naziv , HttpMethod.GET,
					null,new ParameterizedTypeReference<List<Dijagnoza>>() {});
			
			int statusCode=response.getStatusCode().value();
			
		
			List<Dijagnoza>dijagnoze=response.getBody();
			
			assertEquals(200,statusCode);
			assertNotNull(dijagnoze.get(0));
			for(Dijagnoza d : dijagnoze) {
				assertTrue(d.getNaziv().contains(naziv));
			}
		}
		
		
		@Test
		@Order(4)
		void testCreateDijagnoza() {
			Dijagnoza dijagnoza=new Dijagnoza();
			dijagnoza.setNaziv("Post dijagnoza");
			dijagnoza.setOpis("Post oznaka");
			dijagnoza.setOznaka("Oznaka post");
			
			HttpEntity<Dijagnoza> entity=new HttpEntity<Dijagnoza>(dijagnoza);
			createHighestId();
			
			ResponseEntity<Dijagnoza>response=template.exchange("/dijagnoza",HttpMethod.POST,
					entity,Dijagnoza.class);
			
			assertEquals(201,response.getStatusCode().value());
			assertEquals("/dijagnoza/id/"+highestId,response.getHeaders().getLocation().getPath());
			
			assertEquals(dijagnoza.getNaziv(),response.getBody().getNaziv());
			assertEquals(dijagnoza.getAdresa(),response.getBody().getAdresa());
			assertEquals(dijagnoza.getOznaka(),response.getBody().getOznaka());
		}
		
		
		@Test
		@Order(5)
		void testGetDijagnozaByOpis() {
			String opis="nadimanje";
			ResponseEntity<List<Dijagnoza>>response=template.exchange("/dijagnoza/opis/"+opis , HttpMethod.GET,
					null,new ParameterizedTypeReference<List<Dijagnoza>>() {});
			
			int statusCode=response.getStatusCode().value();
			
		
			List<Dijagnoza>dijagnoze=response.getBody();
			
			assertEquals(200,statusCode);
			assertNotNull(dijagnoze.get(0));
			for(Dijagnoza d : dijagnoze) {
				assertTrue(d.getOpis().contains(opis));
			}
		}
		
		@Test
		@Order(6)
		void testGetDijagnozaByOznaka() {
			String oznaka="OO";
			ResponseEntity<List<Dijagnoza>>response=template.exchange("/dijagnoza/oznaka/"+oznaka , HttpMethod.GET,
					null,new ParameterizedTypeReference<List<Dijagnoza>>() {});
			
			int statusCode=response.getStatusCode().value();
			
		
			List<Dijagnoza>dijagnoze=response.getBody();
			
			assertEquals(200,statusCode);
			assertNotNull(dijagnoze.get(0));
			for(Dijagnoza d : dijagnoze) {
				assertTrue(d.getOznaka().contains(oznaka));
			}
		}
		
		@Test
		@Order(7)
		void testUpdateDijagnoza() {
			Dijagnoza dijagnoza=new Dijagnoza();
			dijagnoza.setNaziv("put dijagnoza");
			dijagnoza.setOpis("put oznaka");
			dijagnoza.setOznaka("Oznaka put");
			
			HttpEntity<Dijagnoza> entity=new HttpEntity<Dijagnoza>(dijagnoza);
			getHighestId();
			
			ResponseEntity<Dijagnoza>response=template.exchange("/dijagnoza/id/"+highestId,HttpMethod.PUT,
					entity,Dijagnoza.class);
			
			assertEquals(200,response.getStatusCode().value());
		
			
			assertEquals(dijagnoza.getNaziv(),response.getBody().getNaziv());
			assertEquals(dijagnoza.getAdresa(),response.getBody().getAdresa());
			assertEquals(dijagnoza.getOznaka(),response.getBody().getOznaka());
		}
		
	@Test
	@Order(8)
	void testDeleteDijagnoza() {
		getHighestId();
		ResponseEntity<String>response=template.exchange("/dijagnoza/id/"+highestId,HttpMethod.DELETE,
				null,String.class);
		assertEquals(200,response.getStatusCode().value());
		assertTrue(response.getBody().contains("has been deleted"));
	}

			

}
		


