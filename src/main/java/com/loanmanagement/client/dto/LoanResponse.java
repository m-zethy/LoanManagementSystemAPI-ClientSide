package com.loanmanagement.client.dto;


// IMPORT JAVA LIBRARY ===== //
import java.math.BigDecimal;
import java.time.LocalDateTime;


// MAIN CLASS ===== //
public class LoanResponse {

    // VARIABLES ===== //
    private Integer loanId;
    private Integer loanBorrowerId;
    private BigDecimal loanPrincipalAmount;
    private String loanInterestType;
    private BigDecimal loanInterestRate;
    private BigDecimal loanNumberInYears;
    private BigDecimal loanAccumulatedInterest;
    private BigDecimal loanFutureValue;
    private BigDecimal loanOutstandingBalance;
    private String loanStatus;
    private LocalDateTime loanDateOfCreation;
    private LocalDateTime loanLatestUpdate;


    // CONSTRUCTORS ===== //
    public LoanResponse() {}

    public LoanResponse(
            Integer loanId,
            Integer loanBorrowerId,
            BigDecimal loanPrincipalAmount,
            String loanInterestType,
            BigDecimal loanInterestRate,
            BigDecimal loanNumberInYears,
            BigDecimal loanAccumulatedInterest,
            BigDecimal loanFutureValue,
            BigDecimal loanOutstandingBalance,
            String loanStatus,
            LocalDateTime loanDateOfCreation,
            LocalDateTime loanLatestUpdate
    ) {

        this.loanId = loanId;
        this.loanBorrowerId = loanBorrowerId;
        this.loanPrincipalAmount = loanPrincipalAmount;
        this.loanInterestType = loanInterestType;
        this.loanInterestRate = loanInterestRate;
        this.loanNumberInYears = loanNumberInYears;
        this.loanAccumulatedInterest = loanAccumulatedInterest;
        this.loanFutureValue = loanFutureValue;
        this.loanOutstandingBalance = loanOutstandingBalance;
        this.loanStatus = loanStatus;
        this.loanDateOfCreation = loanDateOfCreation;
        this.loanLatestUpdate = loanLatestUpdate;
    }

    public Integer getLoanId() {

        return loanId;
    }

    public void setLoanId(Integer loanId) {

        this.loanId = loanId;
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

    public LocalDateTime getLoanDateOfCreation() {

        return loanDateOfCreation;
    }

    public void setLoanDateOfCreation(LocalDateTime loanDateOfCreation) {

        this.loanDateOfCreation = loanDateOfCreation;
    }

    public LocalDateTime getLoanLatestUpdate() {

        return loanLatestUpdate;
    }

    public void setLoanLatestUpdate(LocalDateTime loanLatestUpdate) {

        this.loanLatestUpdate = loanLatestUpdate;
    }

    public BigDecimal getLoanAccumulatedInterest() {

        return loanAccumulatedInterest;
    }

    public void setLoanAccumulatedInterest(BigDecimal loanAccumulatedInterest) {

        this.loanAccumulatedInterest = loanAccumulatedInterest;
    }

    public BigDecimal getLoanFutureValue() {

        return loanFutureValue;
    }

    public void setLoanFutureValue(BigDecimal loanFutureValue) {

        this.loanFutureValue = loanFutureValue;
    }

    public BigDecimal getLoanOutstandingBalance() {

        return loanOutstandingBalance;
    }

    public void setLoanOutstandingBalance(BigDecimal loanOutstandingBalance) {

        this.loanOutstandingBalance = loanOutstandingBalance;
    }

}
