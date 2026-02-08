package dev.benish.tableinheritance.SingleTable;

import jakarta.persistence.Entity;

@Entity(name = "st_tas")
public class TA extends User {
    private Integer noOfHelpRequest;
}
