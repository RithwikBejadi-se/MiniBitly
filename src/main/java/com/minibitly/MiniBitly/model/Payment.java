package com.minibitly.MiniBitly.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "payments")
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String bankName;
    private String borrowerName;
    private double lumpSumAmount;
    private int emiNumber;
}
