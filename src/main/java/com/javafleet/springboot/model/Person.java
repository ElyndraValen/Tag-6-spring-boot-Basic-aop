package com.javafleet.springboot.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Person Entity
 * Einfaches Model für unsere Person-Verwaltung
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    
    public String getFullName() {
        return firstname + " " + lastname;
    }
}
