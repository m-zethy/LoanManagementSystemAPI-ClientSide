package com.loanmanagement.client.service;


// IMPORT PACKAGES ===== //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.http.BorrowerApi;
import com.loanmanagement.client.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import javax.swing.*;
import java.net.http.HttpResponse;
import java.sql.SQLException;
import java.time.LocalDate;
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

        initializeBorrowerContainer().thenAccept(response -> SwingUtilities.invokeLater(() -> {

            response.forEach(borrowerContainer::putIfAbsent);
        }));
    }


    // INITIALIZATION METHODS ===== //
    public CompletableFuture<HashMap<Integer, BorrowerResponse>> initializeBorrowerContainer() {

        return borrowerApi.getAllBorrowers();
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

}
