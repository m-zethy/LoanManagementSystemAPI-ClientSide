package com.loanmanagement.client.dto;


// IMPORT JAVA LIBRARY ===== //
import java.time.LocalDate;
import java.time.LocalDateTime;


// MAIN CLASS ===== //
public class BorrowerResponse {

    private Integer borrowerId;
    private String borrowerName;
    private LocalDate borrowerBirthday;
    private Character borrowerGender;
    private String borrowerAddress;
    private String borrowerPhoneNo;
    private String borrowerEmailAddress;
    private String borrowerStatus;
    private LocalDateTime borrowerDateOfCreation;
    private LocalDateTime borrowerLatestUpdate;

    public BorrowerResponse() {}

    public BorrowerResponse(
            Integer borrowerId,
            String borrowerName,
            LocalDate borrowerBirthday,
            Character borrowerGender,
            String borrowerAddress,
            String borrowerPhoneNo,
            String borrowerEmailAddress,
            String borrowerStatus,
            LocalDateTime borrowerDateOfCreation,
            LocalDateTime borrowerLatestUpdate
    ) {

        this.borrowerId = borrowerId;
        this.borrowerName = borrowerName;
        this.borrowerBirthday = borrowerBirthday;
        this.borrowerGender = borrowerGender;
        this.borrowerAddress = borrowerAddress;
        this.borrowerPhoneNo = borrowerPhoneNo;
        this.borrowerEmailAddress = borrowerEmailAddress;
        this.borrowerStatus = borrowerStatus;
        this.borrowerDateOfCreation = borrowerDateOfCreation;
        this.borrowerLatestUpdate = borrowerLatestUpdate;
    }

    public Integer getBorrowerId() {

        return borrowerId;
    }

    public void setBorrowerId(Integer borrowerId) {

        this.borrowerId = borrowerId;
    }

    public String getBorrowerName() {

        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {

        this.borrowerName = borrowerName;
    }

    public LocalDate getBorrowerBirthday() {

        return borrowerBirthday;
    }

    public void setBorrowerBirthday(LocalDate borrowerBirthday) {

        this.borrowerBirthday = borrowerBirthday;
    }

    public Character getBorrowerGender() {

        return borrowerGender;
    }

    public void setBorrowerGender(Character borrowerGender) {

        this.borrowerGender = borrowerGender;
    }

    public String getBorrowerAddress() {

        return borrowerAddress;
    }

    public void setBorrowerAddress(String borrowerAddress) {

        this.borrowerAddress = borrowerAddress;
    }

    public String getBorrowerPhoneNo() {

        return borrowerPhoneNo;
    }

    public void setBorrowerPhoneNo(String borrowerPhoneNo) {

        this.borrowerPhoneNo = borrowerPhoneNo;
    }

    public String getBorrowerEmailAddress() {

        return borrowerEmailAddress;
    }

    public void setBorrowerEmailAddress(String borrowerEmailAddress) {

        this.borrowerEmailAddress = borrowerEmailAddress;
    }

    public String getBorrowerStatus() {

        return borrowerStatus;
    }

    public void setBorrowerStatus(String borrowerStatus) {

        this.borrowerStatus = borrowerStatus;
    }

    public LocalDateTime getBorrowerDateOfCreation() {

        return borrowerDateOfCreation;
    }

    public void setBorrowerDateOfCreation(LocalDateTime borrowerDateOfCreation) {

        this.borrowerDateOfCreation = borrowerDateOfCreation;
    }

    public LocalDateTime getBorrowerLatestUpdate() {

        return borrowerLatestUpdate;
    }

    public void setBorrowerLatestUpdate(LocalDateTime borrowerLatestUpdate) {

        this.borrowerLatestUpdate = borrowerLatestUpdate;
    }
}
