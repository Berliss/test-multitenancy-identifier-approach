package com.blueskies.testmultitenancyidentifierapproach.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@ToString
public class Person {
    @Id
    private Long id;
    private String firstName;
    private String lastName;
}
