package com.minibitly.MiniBitly.dto;

import lombok.Data;

@Data
public class LoanRequestDTO {
    private String bankName;
    private String borrowerName;
    private double principal;
    private int tenure;
    private int rateOfInterest;
}
