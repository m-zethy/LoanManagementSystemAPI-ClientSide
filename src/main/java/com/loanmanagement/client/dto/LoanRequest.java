package com.loanmanagement.client.dto;


// IMPORT JAVA LIBRARY ===== //
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;


// MAIN CLASS ===== //
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoanRequest {

    // VARIABLES ===== //
    private Integer loanBorrowerId;
    private BigDecimal loanPrincipalAmount;
    private String loanInterestType;
    private BigDecimal loanInterestRate;
    private BigDecimal loanNumberInYears;
    private String loanStatus;

    public LoanRequest() {}

    public LoanRequest(
            Integer loanBorrowerId,
            BigDecimal loanPrincipalAmount,
            String loanInterestType,
            BigDecimal loanInterestRate,
            BigDecimal loanNumberInYears,
            String loanStatus
    ) {

        this.loanBorrowerId = loanBorrowerId;
        this.loanPrincipalAmount = loanPrincipalAmount;
        this.loanInterestType = loanInterestType;
        this.loanInterestRate = loanInterestRate;
        this.loanNumberInYears = loanNumberInYears;
        this.loanStatus = loanStatus;
    }

    public Integer getLoanBorrowerId() {

        return loanBorrowerId;
    }

    public void setLoanBorrowerId(Integer loanBorrowerId) {

        this.loanBorrowerId = loanBorrowerId;
    }

    public BigDecimal getLoanPrincipalAmount() {

        return loanPrincipalAmount;
    }

    public void setLoanPrincipalAmount(BigDecimal loanPrincipalAmount) {

        this.loanPrincipalAmount = loanPrincipalAmount;
    }

    public String getLoanInterestType() {

        return loanInterestType;
    }

    public void setLoanInterestType(String loanInterestType) {

        this.loanInterestType = loanInterestType;
    }

    public BigDecimal getLoanInterestRate() {

        return loanInterestRate;
    }

    public void setLoanInterestRate(BigDecimal loanInterestRate) {

        this.loanInterestRate = loanInterestRate;
    }

    public BigDecimal getLoanNumberInYears() {

        return loanNumberInYears;
    }

    public void setLoanNumberInYears(BigDecimal loanNumberInYears) {

        this.loanNumberInYears = loanNumberInYears;
    }

    public String getLoanStatus() {

        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {

        this.loanStatus = loanStatus;
    }
}
