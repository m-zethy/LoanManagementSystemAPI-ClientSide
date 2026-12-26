package com.loanmanagement.client.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.client.dto.BorrowerResponse;
import com.loanmanagement.client.http.LoanApi;
import com.loanmanagement.client.dto.LoanResponse;


// IMPORT JACKSON LIBRARY ===== //
import com.fasterxml.jackson.core.JsonProcessingException;


// IMPORT JAVA LIBRARY ===== //
import javax.swing.*;
import java.math.BigDecimal;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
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
    }


    // INITIALIZATION METHODS ===== //
    public CompletableFuture<Void> initializeLoanContainer() {

        return loanApi.getAllLoans().thenAccept(response -> {

            response.forEach(loanContainer::putIfAbsent);
        });
    }


    // ACCESS METHODS ===== //
    public HashMap<Integer, LoanResponse> getLoanContainer() {

        return loanContainer;
    }

    public LoanResponse getLoanById(int loanId) {

        return loanContainer.get(loanId);
    }

    public ArrayList<String> getLoanIdsAndNames() {

        ArrayList<String> array = new ArrayList<>();

        for (LoanResponse loan : loanContainer.values()) {

            array.add("L" + loan.getLoanId() + " - B" + loan.getLoanBorrowerId());
        }

        return array;
    }

    public ArrayList<String> getLoanStatusesByBorrowerId(int borrowerId) {

        ArrayList<String> array = new ArrayList<>();

        for (LoanResponse loan : loanContainer.values()) {

            if (loan.getLoanBorrowerId() == borrowerId) {

                array.add(loan.getLoanStatus());
            }
        }

        return array;
    }


    // CREATE METHOD ===== //
    public CompletableFuture<LoanResponse> createLoan(
            int loanBorrowerId,
            BigDecimal loanPrincipalAmount,
            String loanInterestType_temp,
            BigDecimal loanInterestRate,
            BigDecimal loanTimeNumber,
            String loanTimeType
    ) throws JsonProcessingException {

        loanAccountBorrowerIDValidator(loanBorrowerId);
        loanAccountPrincipalAmountValidator(loanPrincipalAmount);
        loanAccountInterestTypeValidator(loanInterestType_temp);
        loanAccountInterestRateValidator(loanInterestRate);
        loanAccountTimeNumberValidator(loanTimeNumber);
        loanAccountTimeTypeValidator(loanTimeType);

        BigDecimal loanNumberInYears = null;

        if (loanTimeType.toLowerCase().trim().contains("week")) {

            loanNumberInYears = (loanTimeNumber.multiply(
                    new BigDecimal("365").divide(new BigDecimal("52"))
            )).divide(new BigDecimal("365"));
        } else if (loanTimeType.toLowerCase().trim().contains("month")) {

            loanNumberInYears = (loanTimeNumber.multiply(
                    new BigDecimal("365").divide(new BigDecimal("12"))
            )).divide(new BigDecimal("365"));
        } else if (loanTimeType.toLowerCase().trim().contains("year")) {

            loanNumberInYears = loanTimeNumber;
        } else throw new IllegalArgumentException("Invalid time unit.");

        String loanInterestType = "";

        if (loanInterestType_temp.toLowerCase().contains("simple")) {

            loanInterestType = "SIMPLE";
        } else if (loanInterestType_temp.toLowerCase().contains("compound")) {

            loanInterestType = "COMPOUND";
        } else throw new IllegalArgumentException("Interest type is not under option.");

        return loanApi.insertLoan(
                loanBorrowerId,
                loanPrincipalAmount,
                loanInterestType,
                loanInterestRate,
                loanNumberInYears
        ).thenApply(response -> {

            loanContainer.put(response.getLoanId(), response);

            return response;
        });
    }


    // DELETE METHODS ===== //
    public CompletableFuture<HttpResponse<String>> deleteLoan(int loanId) {

        return loanApi.deleteLoan(loanId).thenApply(response -> {

            return response;
        });
    }

    // VALIDATOR (HELPER) METHODS ============================================ //
    private void loanAccountBorrowerIDValidator(int loanAccountBorrowerID_temp) {

        if (loanAccountBorrowerID_temp < 1100001 && loanAccountBorrowerID_temp > 1199999) {

            throw new IllegalArgumentException("Invalid borrower id.");
        }
    }

    private void loanAccountPrincipalAmountValidator(BigDecimal loanAccountPrincipalAmount_temp) {

        if (loanAccountPrincipalAmount_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Amount inputted must be greater than zero.");
        }
    }

    private void loanAccountInterestTypeValidator(String loanAccountInterestType_temp) {

        if (loanAccountInterestType_temp == null || loanAccountInterestType_temp.isBlank()) {

            throw new IllegalArgumentException("Interest type cannot be blank.");
        }

        if (!loanAccountInterestType_temp.toLowerCase().contains("simple") && !loanAccountInterestType_temp.toLowerCase().contains("compound")) {

            throw new IllegalArgumentException("Chosen interest type is invalid.");
        }
    }

    private void loanAccountInterestRateValidator(BigDecimal loanAccountInterestRate_temp) {

        if (loanAccountInterestRate_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Interest rate must be greater than zero.");
        }
    }

    private void loanAccountTimeNumberValidator(BigDecimal loanAccountInterestRate_temp) {

        if (loanAccountInterestRate_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Number of time must be greater than zero.");
        }
    }

    private void loanAccountTimeTypeValidator(String loanAccountTimeType_temp) {

        if (loanAccountTimeType_temp == null || loanAccountTimeType_temp.isBlank()) {

            throw new IllegalArgumentException("Interest type cannot be blank.");
        }

        if (!loanAccountTimeType_temp.toLowerCase().contains("year") &&
                !loanAccountTimeType_temp.toLowerCase().contains("month") &&
                !loanAccountTimeType_temp.toLowerCase().contains("week")
        ) {

            throw new IllegalArgumentException("Chosen time unit is invalid.");
        }
    }

    private void loanAccountStatusValidator(String loanAccountStatus_temp) {

        if (!java.util.Set.of(
                "ACTIVE",
                "INACTIVE",
                "FULLY PAID"
        ).contains(loanAccountStatus_temp)) {

            throw new IllegalArgumentException("Invalid loan account status.");
        }
    }

}
