package dev.benish.tableinheritance.SingleTable;

import jakarta.persistence.Entity;

@Entity(name = "st_instructors")
public class Instructor extends User {
    private Double ratings;
}
