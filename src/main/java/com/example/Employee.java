
package com.example;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Employee extends PanacheEntity {
    public String name;
    public String role;
    public double salary;
}
