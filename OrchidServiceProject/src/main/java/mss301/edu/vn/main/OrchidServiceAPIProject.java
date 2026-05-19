package mss301.edu.vn.main;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({"mss301.edu.vn.controllers", "mss301.edu.vn.services", "mss301.edu.vn.configs"})
@EnableJpaRepositories(basePackages = "mss301.edu.vn.repositories")
@EntityScan(basePackages = "mss301.edu.vn.pojos")
public class OrchidServiceAPIProject {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(OrchidServiceAPIProject.class, args);
    }
}
