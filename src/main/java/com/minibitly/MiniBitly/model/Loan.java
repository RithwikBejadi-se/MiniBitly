package com.minibitly.MiniBitly.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "loans")
@Data
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bankName;
    private String borrowerName;
    private double principal;
    private int tenure;
    private double rateOfInterest;
    private double interest;
    private double payableAmount;
    private double emi;
}