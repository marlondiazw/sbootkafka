package com.sboot.provider.SpringBootProvider;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class SpringBootProviderApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProviderApplication.class, args);
	}


//    @Override //implements CommandLineRunner
//    public void run(String... args) throws Exception {
//        System.out.println("Hola...");
//    }

    @Bean
    CommandLineRunner init1 (KafkaTemplate<String, String> kafkaTemplate){
        return args -> {
            kafkaTemplate.send("viajes","Busco viaje 1 año 2016");
        };
    }
}
