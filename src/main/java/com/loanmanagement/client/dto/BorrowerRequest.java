package com.loanmanagement.client.dto;


// IMPORT JAVA LIBRARY ===== //
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;


// MAIN CLASS ===== //
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BorrowerRequest {

    // VARIABLES ===== //)
    private String borrowerName;
    private LocalDate borrowerBirthday;
    private Character borrowerGender;
    private String borrowerAddress;
    private String borrowerPhoneNo;
    private String borrowerEmailAddress;
    private String borrowerStatus;


    // CONSTRUCTORS ===== //
    public BorrowerRequest() {}

    public BorrowerRequest(
            String borrowerName,
            LocalDate borrowerBirthday,
            Character borrowerGender,
            String borrowerAddress,
            String borrowerPhoneNo,
            String borrowerEmailAddress,
            String borrowerStatus
    ) {

        this.borrowerName = borrowerName;
        this.borrowerBirthday = borrowerBirthday;
        this.borrowerGender = borrowerGender;
        this.borrowerAddress = borrowerAddress;
        this.borrowerPhoneNo = borrowerPhoneNo;
        this.borrowerEmailAddress = borrowerEmailAddress;
        this.borrowerStatus = borrowerStatus;
    }


    // GET METHODS ===== //

    public String getBorrowerName() {

        return borrowerName;
    }

    public LocalDate getBorrowerBirthday() {

        return borrowerBirthday;
    }

    public Character getBorrowerGender() {

        return borrowerGender;
    }

    public String getBorrowerAddress() {

        return borrowerAddress;
    }

    public String getBorrowerPhoneNo() {

        return borrowerPhoneNo;
    }

    public String getBorrowerEmailAddress() {

        return borrowerEmailAddress;
    }

    public String getBorrowerStatus() {

        return borrowerStatus;
    }


    // SET METHODS ===== //

    public void setBorrowerName(String borrowerName) {

        this.borrowerName = borrowerName;
    }

    public void setBorrowerBirthday(LocalDate borrowerBirthday) {

        this.borrowerBirthday = borrowerBirthday;
    }

    public void setBorrowerGender(Character borrowerGender) {

        this.borrowerGender = borrowerGender;
    }

    public void setBorrowerAddress(String borrowerAddress) {

        this.borrowerAddress = borrowerAddress;
    }

    public void setBorrowerPhoneNo(String borrowerPhoneNo) {

        this.borrowerPhoneNo = borrowerPhoneNo;
    }

    public void setBorrowerEmailAddress(String borrowerEmailAddress) {

        this.borrowerEmailAddress = borrowerEmailAddress;
    }

    public void setBorrowerStatus(String borrowerStatus) {

        this.borrowerStatus = borrowerStatus;
    }
}
