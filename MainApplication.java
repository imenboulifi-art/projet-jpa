package jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MainApplication {
    public static void main(String[] args) {
        try {
            SpringApplication.run(MainApplication.class, args);
            System.out.println("==================================");
            System.out.println("SUCCESS : LE SERVEUR EST PRET !");
            System.out.println("==================================");
        } catch (Exception e) {
            System.out.println("ERREUR AU DEMARRAGE : " + e.getMessage());
            e.printStackTrace();
        }
    }
}