package mss301.edu.vn.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableFeignClients(basePackages = "mss301.edu.vn.services")
@ComponentScan({ "mss301.edu.vn.controllers","mss301.edu.vn.services" })
@EnableJpaRepositories(basePackages = "mss301.edu.vn.repositories")
@EntityScan(basePackages = "mss301.edu.vn.pojos")
public class OrderServiceProject {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceProject.class, args);
    }
}