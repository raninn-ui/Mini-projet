package com.ranine.company;

import com.ranine.company.entities.Company;
import com.ranine.company.repos.CompanyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CompanyMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CompanyMicroserviceApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(CompanyRepository companyRepository) {
        return args -> {
            companyRepository.save(Company.builder()
                    .comName("Info Tech Company")
                    .comCode("IT")
                    .build());
            companyRepository.save(Company.builder()
                    .comName("Marketing place")
                    .comCode("MK")
                    .build());
        };
    }

}
