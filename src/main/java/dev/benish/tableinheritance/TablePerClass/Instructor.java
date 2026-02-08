package dev.benish.tableinheritance.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name = "tpc_instructors")
public class Instructor extends User{
    private Double ratings;
}
