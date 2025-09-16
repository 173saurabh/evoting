package com.ev.evoting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class EvotingApplication {

	public static void main(String[] args) {
		SpringApplication.run(EvotingApplication.class, args);
	}

}
