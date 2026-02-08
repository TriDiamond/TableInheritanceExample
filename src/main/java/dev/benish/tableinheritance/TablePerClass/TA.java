package dev.benish.tableinheritance.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name = "tpc_tas")
public class TA extends User{
    private Integer noOfHelpRequest;
}
