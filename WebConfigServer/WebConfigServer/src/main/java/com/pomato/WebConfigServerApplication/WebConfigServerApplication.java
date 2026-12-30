package com.pomato.WebConfigServerApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class WebConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebConfigServerApplication.class, args);
	}

}
