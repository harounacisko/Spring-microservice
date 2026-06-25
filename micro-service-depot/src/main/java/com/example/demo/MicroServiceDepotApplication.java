package com.example.demo;

import com.example.demo.dao.DepotRepository;
import com.example.demo.model.Depot;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class MicroServiceDepotApplication {

    public static void main(String[] args) {

        SpringApplication.run(MicroServiceDepotApplication.class, args);
    }

    @Bean
    ApplicationRunner start(DepotRepository depotRepository){
        return args -> {
            depotRepository.save(new Depot("Consignation"));
            depotRepository.save(new Depot("Foid"));
        };
    }
}
