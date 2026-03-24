package com.company.software.client;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

import com.company.software.dto.LocationDto;

@Component
public class LocationRestClient {
	@Autowired
	private RestClient restClient;

	// ============================================ CREATE ============================================

	public void init() {
		try {
			restClient.post().uri("/init").retrieve().toBodilessEntity();
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void createLocalita(Integer id, String nome, Float temperatura) {
		try {
			LocationDto localitaDto = restClient.post().uri("/createLocalita").contentType(MediaType.APPLICATION_JSON)
					.body(new LocationDto(nome, temperatura)).retrieve().body(LocationDto.class);
			System.out.println(localitaDto.toString());
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

	// ============================================ READ ============================================

	public void getLocalitaById(Integer id) {
		try {
			LocationDto pDto = restClient.get().uri("/getById/{id}", id).retrieve().body(LocationDto.class);
			System.out.println(pDto.toString());
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

	public void getAllLocalita() {
		try {
			List<LocationDto> pDtoList = restClient.get().uri("/getAll").retrieve()
					.body(new ParameterizedTypeReference<>() {
					});
			pDtoList.forEach(System.out::println);
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

	// ============================================ UPDATE ============================================

	public void putLocalita(Integer id, String nome, Float temperatura) {
		try {
			LocationDto pDto = restClient.put().uri("/update/{id}", id).contentType(MediaType.APPLICATION_JSON)
					.body(new LocationDto(nome, temperatura)).retrieve().body(LocationDto.class);
			System.out.println(pDto.toString());
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}
	
	public void patchLocalita(Integer id, String nome, Float temperatura) {
		try {
			LocationDto pDto = restClient.patch().uri("/patch/{id}", id).contentType(MediaType.APPLICATION_JSON)
					.body(new LocationDto(null, nome, temperatura)).retrieve().body(LocationDto.class);
			System.out.println(pDto.toString());
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

	// ============================================ DELETE ============================================

	public void deleteTemperaturaUnder(Float temperatura) {
		try {
			
			ResponseEntity<Void> re = restClient.delete().uri("/deleteByTempUnder/{temp}", temperatura).retrieve().toBodilessEntity();
			System.out.println(re.getStatusCode());
			
		} catch (HttpClientErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (HttpServerErrorException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}