package com.loanmanagement.client.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.client.dto.BorrowerResponse;
import com.loanmanagement.client.http.LoanApi;
import com.loanmanagement.client.dto.LoanResponse;


// IMPORT JACKSON LIBRARY ===== //
import com.fasterxml.jackson.core.JsonProcessingException;


// IMPORT JAVA LIBRARY ===== //
import javax.swing.*;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ===== /
public class LoanService {

    // VARIABLES ===== //
    private final LoanApi loanApi;

    private HashMap<Integer, LoanResponse> loanContainer;


    // CONSTRUCTOR ===== //
    public LoanService(LoanApi loanApi) {

        this.loanApi = loanApi;
        loanContainer = new HashMap<>();

        initializeLoanContainer().thenAccept(response -> SwingUtilities.invokeLater(() -> {

            response.forEach(loanContainer::putIfAbsent);
        }));
    }


    // INITIALIZATION METHODS ===== //
    public CompletableFuture<HashMap<Integer, LoanResponse>> initializeLoanContainer() {

        return loanApi.getAllLoans();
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
