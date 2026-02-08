package dev.benish.tableinheritance.SingleTable;

import jakarta.persistence.Entity;

@Entity(name = "st_mentors")
public class Mentor extends User {
    private String company;
}
