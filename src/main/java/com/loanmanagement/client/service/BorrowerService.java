package com.loanmanagement.client.service;


// IMPORT PACKAGES =========================================================== //
import DomainClasses.BorrowerDetails;
import DataStorageClasses.BorrowerDataManagement;
import GUI.MainFrame_New;


// IMPORT JAVA LIBRARY ======================================================= //
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


// MAIN CLASS ================================================================ //
public class BorrowerManagement {

    // MAIN VARIABLES ======================================================== //
    private static BorrowerDataManagement borrowerDataManagement;


    // CONSTRUCTOR =========================================================== //
    public BorrowerManagement() {

        borrowerDataManagement = new BorrowerDataManagement();
    }


    // GETTERS METHOD ======================================================== //
    public HashMap<Integer, BorrowerDetails> getAllBorrowers() throws SQLException {

        return borrowerDataManagement.getBorrowersDatabase();
    }

    public List<Integer> getAllBorrowerID() throws SQLException {

        List<Integer> listContainer = new ArrayList<>();
        HashMap<Integer, BorrowerDetails> borrowerContainer = borrowerDataManagement.getBorrowersDatabase();

        for (BorrowerDetails borrower : borrowerContainer.values()) {

            if (borrower == null) continue;

            int option = borrower.getBorrowerID();
            listContainer.add(option);
        }

        return listContainer;
    }

    public BorrowerDetails getBorrower(int borrowerID_temp) throws SQLException {

        return borrowerDataManagement.getBorrower(borrowerID_temp);
    }

    public String getBorrowerName(int borrowerID) throws SQLException {

        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);

        return borrower.getBorrowerName();
    }

    public LocalDate getBorrowerAge(int borrowerID) throws SQLException {

        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);

        return borrower.getBorrowerBirthday();
    }

    public char getBorrowerGender(int borrowerID) throws SQLException {

        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);

        return borrower.getBorrowerGender();
    }

    public String getBorrowerStatus(int borrowerID) throws SQLException {

        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);

        return borrower.getBorrowerStatus();
    }


    // CREATE & DELETE METHOD ================================================ //
    public int createBorrowerAccount(
            String borrowerName_temp,
            LocalDate borrowerBirthday_temp,
            char borrowerGender_temp,
            String borrowerAddress_temp,
            String borrowerPhoneNo_temp,
            String borrowerEmailAddress_temp
    ) throws SQLException {

        borrowerNameValidator(borrowerName_temp);
        borrowerBirthdayValidator(borrowerBirthday_temp);
        borrowerGenderValidator(borrowerGender_temp);
        borrowerPhoneNoValidator(borrowerPhoneNo_temp);
        borrowerEmaiAddressValidator(borrowerEmailAddress_temp);

        int borrowerID_temp = borrowerDataManagement.insertBorrower(
                borrowerName_temp,
                borrowerBirthday_temp,
                borrowerGender_temp,
                borrowerAddress_temp,
                borrowerPhoneNo_temp,
                borrowerEmailAddress_temp
        );

        MainFrame_New.getDashboardPanel().refreshDashboard();
        return borrowerID_temp;
    }

    public void deleteBorrowerDetails(int borrowerID_temp) throws SQLException {

        borrowerDataManagement.deleteBorrower(borrowerID_temp);
    }


    // UPDATE METHODS ======================================================== //
    public void updateBorrowerStatus(int borrowerID_temp, String newBorrowerStatus) throws SQLException {

        borrowerDataManagement.updateBorrowerStatus(borrowerID_temp, newBorrowerStatus);

        borrowerStatusValidator(newBorrowerStatus);
        MainFrame_New.getBorrowerAccountPanel().updateBorrowerCardStatus(borrowerID_temp, newBorrowerStatus);
    }


    // VALIDATORS METHOD ===================================================== //
    private void borrowerNameValidator(String borrowerName_temp) {

        if (borrowerName_temp == null || borrowerName_temp.isBlank()) {

            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
    }

    private void borrowerBirthdayValidator(LocalDate borrowerBirthday_temp) {

        if (ChronoUnit.YEARS.between(borrowerBirthday_temp, LocalDate.now()) < 18) {

            throw new IllegalArgumentException("Borrower under 18 cannot create their own account.");
        }
    }

    private void borrowerGenderValidator(char borrowerGender_temp) {

        if (borrowerGender_temp != 'M' && borrowerGender_temp != 'm' &&
                borrowerGender_temp != 'F' && borrowerGender_temp != 'f' &&
                borrowerGender_temp != ' ' && borrowerGender_temp != '\0'
        ) {

            throw  new IllegalArgumentException("Invalid borrower gender input.");
        }
    }

    private void borrowerPhoneNoValidator(String borrowerPhoneNo_temp) {

        if (borrowerPhoneNo_temp == null || borrowerPhoneNo_temp.isBlank()) {

            throw new IllegalArgumentException("Borrower phone number cannot be empty.");
        }

        if (!borrowerPhoneNo_temp.trim().matches("[0-9+()\\-\\s]+")) {

            throw new IllegalArgumentException("Phone number contains invalid characters.");
        }

        String digitsOnly = borrowerPhoneNo_temp.trim().replaceAll("\\D", "");

        if (digitsOnly.length() < 7 || digitsOnly.length() > 15) {

            throw new IllegalArgumentException("Phone number must contain 7 to 15 digits.");
        }
    }

    private void borrowerEmaiAddressValidator(String borrowerEmailAddress_temp) {

        if (!borrowerEmailAddress_temp.isBlank()) {

            if (!borrowerEmailAddress_temp.trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                throw new IllegalArgumentException("Please enter a valid email address.");
            }
        }
    }

    private void borrowerStatusValidator(String borrowerStatus_temp) {

        if (!java.util.Set.of(
                "ACTIVE",
                "INACTIVE"
        ).contains(borrowerStatus_temp)) {

            throw new IllegalArgumentException("Invalid borrower status.");
        }
    }

}
s", borrowerAccountPanel);