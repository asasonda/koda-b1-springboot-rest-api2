package com.kodaticketing.koda_ticket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan 
public class KodaTicketApplication {
	public static void main(String[] args) {
		SpringApplication.run(KodaTicketApplication.class, args);
	}

}
