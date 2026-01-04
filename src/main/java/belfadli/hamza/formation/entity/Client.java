package belfadli.hamza.formation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Client {
    @Id
    @GeneratedValue
    private long id;
    private String FirstName;
    private String LastName;
    private String Email;
}
