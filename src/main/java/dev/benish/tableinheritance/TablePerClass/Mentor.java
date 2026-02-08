package dev.benish.tableinheritance.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name = "tpc_mentors")
public class Mentor extends User{
    private String company;
}
