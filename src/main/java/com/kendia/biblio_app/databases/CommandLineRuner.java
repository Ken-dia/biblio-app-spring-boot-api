package com.kendia.biblio_app.databases;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CommandLineRuner implements CommandLineRunner {
    final private BookCommande bookCommande;

    public CommandLineRuner(BookCommande bookCommande) {
        this.bookCommande = bookCommande;
    }

    @Override
    public void run(String... args) throws Exception {
        this.bookCommande.saveBook();
    }
}
