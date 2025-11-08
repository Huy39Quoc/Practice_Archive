package fa25.SE190573;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@ComponentScan({"fa25.SE190573.controller","fa25.SE190573.service"})
//@EnableJpaRepositories(basePackages = "fa25.SE190573.repository")
//@EntityScan(basePackages = "fa25.SE190573")
public class PeHsf302TrialSe190573Application {

    public static void main(String[] args) {
        SpringApplication.run(PeHsf302TrialSe190573Application.class, args);
    }

}
