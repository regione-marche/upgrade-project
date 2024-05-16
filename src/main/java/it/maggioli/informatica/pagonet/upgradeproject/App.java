package it.maggioli.informatica.pagonet.upgradeproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import it.maggioli.informatica.pagonet.upgradeproject.config.ApplicationProperties;

@ComponentScan({ "it.maggioli.pagopa.pagonet.*" })
@SpringBootApplication
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }


}
