package com.loanmanagement.client.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.client.http.BorrowerApi;
import com.loanmanagement.client.dto.BorrowerResponse;


// IMPORT JACKSON LIBRARY ===== //
import com.fasterxml.jackson.core.JsonProcessingException;


// IMPORT JAVA LIBRARY ===== //
import javax.swing.*;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ===== /
public class BorrowerService {

    // VARIABLES ===== //
    private final BorrowerApi borrowerApi;

    private HashMap<Integer, BorrowerResponse> borrowerContainer;


    // CONSTRUCTOR ===== //
    public BorrowerService(BorrowerApi borrowerApi) {

        this.borrowerApi = borrowerApi;
        borrowerContainer = new HashMap<>();
    }


    // INITIALIZATION METHODS ===== //
    public CompletableFuture<Void> initializeBorrowerContainer() {

        return borrowerApi.getAllBorrowers().thenAccept(response -> {

            response.forEach(borrowerContainer::putIfAbsent);
        });
    }


    // ACCESS METHODS ===== //
    public HashMap<Integer, BorrowerResponse> getBorrowerContainer() {

        return borrowerContainer;
    }

    public BorrowerResponse getBorrowerById(int borrowrId) {

        return borrowerContainer.get(borrowrId);
    }

    public ArrayList<String> getBorrowerIdsAndNames() {

        ArrayList<String> array = new ArrayList<>();

        for (BorrowerResponse borrower : borrowerContainer.values()) {

            array.add("B" + borrower.getBorrowerId() + " - " + borrower.getBorrowerName());
        }

        return array;
    }


    // CREATE METHOD ===== //
    public CompletableFuture<BorrowerResponse> createBorrower(
            String borrowerName_temp,
            LocalDate borrowerBirthday_temp,
            char borrowerGender_temp,
            String borrowerAddress_temp,
            String borrowerPhoneNo_temp,
            String borrowerEmailAddress_temp
    ) throws JsonProcessingException {

        borrowerNameValidator(borrowerName_temp);
        borrowerBirthdayValidator(borrowerBirthday_temp);
        borrowerGenderValidator(borrowerGender_temp);
        borrowerPhoneNoValidator(borrowerPhoneNo_temp);
        borrowerEmaiAddressValidator(borrowerEmailAddress_temp);

        return borrowerApi.insertBorrower(
                borrowerName_temp,
                borrowerBirthday_temp,
                borrowerGender_temp,
                borrowerAddress_temp,
                borrowerPhoneNo_temp,
                borrowerEmailAddress_temp
        ).thenApply(response -> {

            borrowerContainer.put(response.getBorrowerId(), response);

            return response;
        });
    }


    // DELETE METHODS ===== //
    public CompletableFuture<HttpResponse<String>> deleteBorrower(int borrowerId) {

        return borrowerApi.deleteBorrower(borrowerId).thenApply(response -> {

            return response;
        });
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
