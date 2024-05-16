package it.maggioli.informatica.pagonet.upgradeproject.api;

import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.exception.DatabaseException;
import liquibase.exception.LiquibaseException;
import liquibase.resource.ClassLoaderResourceAccessor;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.maggioli.informatica.pagonet.upgradeproject.config.ApplicationProperties;



@RestController
@RequestMapping("/api/liquibase")
public class LiquibaseController {

    @Autowired
    ApplicationProperties applicationProperties;

    
    @PostMapping("/update")
    public String update() throws Exception {
        try {

            Liquibase liquibase = Optional.of(
                    DriverManager.getConnection(
                            applicationProperties.getDatasourceUrl(),
                            applicationProperties.getDatasourceUsername(),
                            applicationProperties.getDatasourcePassword()))
                    .map(connection -> {
                        // Crea un oggetto JdbcConnection per Liquibase
                        Database database;
                        try {
                            database = DatabaseFactory.getInstance()
                                    .findCorrectDatabaseImplementation(new JdbcConnection(connection));
                        } catch (DatabaseException e) {
                            throw new RuntimeException(e);
                        }
                        return database;
                    })
                    .map(database -> {
                        // Inizializza Liquibase con il changelog e la configurazione
                        return new Liquibase("changelog.xml", new ClassLoaderResourceAccessor(), database);
                    }).get();

            // Applica i changelog al database
            liquibase.update("");

            System.out.println("I changelog sono stati applicati con successo.");
            return "Changelog eseguito con successo.";

        } catch (Exception e) {
            System.err.println("Si è verificato un errore durante l'applicazione dei changelog: " + e.getMessage());
            throw e;
        }

    }


}