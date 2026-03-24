package com.company.software.bin;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

import com.company.software.client.LocationRestClient;

@SpringBootApplication(scanBasePackages = {"com.azienda.esercizioRestClient.client"})
public class Application {

	public static void main(String[] args) {
		
		try (ConfigurableApplicationContext context = SpringApplication.run(Application.class, args)){
			LocationRestClient localitaClient = context.getBean("localitaRestClient",LocationRestClient.class);
			
			localitaClient.init();
			
			localitaClient.getLocalitaById(2);
			
			localitaClient.getAllLocalita();
			
			localitaClient.putLocalita(2, "Bikini Bottom", 47f);
			
			localitaClient.patchLocalita(2, null, 32f);
			
			localitaClient.deleteTemperaturaUnder(50f);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Bean
	public RestClient restClient(@Value("${serverUrl}") String serverUrl) {
		return RestClient.builder().baseUrl(serverUrl).build();
	}

}
