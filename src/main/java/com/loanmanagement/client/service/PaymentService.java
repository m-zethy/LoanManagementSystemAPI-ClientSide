package com.loanmanagement.client.service;


// IMPORT PACKAGES =========================================================== //
import DomainClasses.LoanAccountDetails;
import DomainClasses.PaymentDetails;
import DataStorageClasses.PaymentDataManagement;
import GUI.MainFrame_New;


// IMPORT JAVA LIBRARY ======================================================= //
import java.sql.SQLException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;


// MAIN CLASS ================================================================ //
public class PaymentsManagement {

    // MAIN VARIABLES ======================================================== //
    private final PaymentDataManagement paymentDataManagement;
    private final LoanAccountManagement loanAccountManagement;


    // CONSTRUCTOR =========================================================== //
    public PaymentsManagement() {

        paymentDataManagement = new PaymentDataManagement();
        loanAccountManagement = new LoanAccountManagement();
    }


    // GETTER METHODS ======================================================== //
    public LocalDateTime getPaymentDateOfCreation(int paymentID) throws SQLException {

        PaymentDetails payment = paymentDataManagement.getPayment(paymentID);

        return payment.getPaymentDateOfCreation();
    }

    public HashMap<Integer, PaymentDetails> getAllPayments() throws SQLException {

        return paymentDataManagement.getPaymentsDatabase();
    }

    public ArrayList<PaymentDetails> getAllPaymentsOrdered() throws SQLException {

        ArrayList<PaymentDetails> list = new ArrayList<>();
        HashMap<Integer, PaymentDetails> allPayments = getAllPayments();

        for (PaymentDetails payment : allPayments.values()) {

            if (payment == null) continue;

            list.add(payment);
        }

        return list;
    }

    public BigDecimal getPaymentSum(int paymentLoanAccountID_temp) throws SQLException {

        return paymentDataManagement.getPaymentSum(paymentLoanAccountID_temp);
    }

    public PaymentDetails getPayment(int paymentID_temp) throws SQLException {

        return paymentDataManagement.getPayment(paymentID_temp);
    }

    public ArrayList<String> getPaymentAllLoanAccountIDAndBorrowerID() throws SQLException {

        ArrayList<String> listContainer = new ArrayList<>();
        HashMap<Integer, LoanAccountDetails> loanAccountContainer = loanAccountManagement.getAllLoanAccounts();

        for (LoanAccountDetails loanAccount : loanAccountContainer.values()) {

            if (loanAccount == null) continue;

            String option = "L" + loanAccount.getLoanAccountID()+ " - B" + loanAccount.getLoanAccountBorrowerID();
            listContainer.add(option);
        }

        return listContainer;
    }


    // CREATE & DELETE METHODS =============================================== //
    public int createPayment(
            String paymentTitle_temp,
            int paymentLoanAccountID_temp,
            BigDecimal paymentAmount_temp,
            String paymentMethod_temp
    ) throws SQLException {

        paymentTitleValidator(paymentTitle_temp);
        paymentLoanAccountIDValidator(paymentLoanAccountID_temp);
        paymentAmountValidator(paymentAmount_temp);
        paymentMethodValidator(paymentMethod_temp);

        int paymentID_temp = paymentDataManagement.insertPayment(
                paymentTitle_temp,
                paymentLoanAccountID_temp,
                paymentAmount_temp,
                paymentMethod_temp
        );

        loanAccountManagement.updateLoanAccountOutstandingBalance(paymentLoanAccountID_temp);

        if (loanAccountManagement.getLoanAccountCurrentOutandingBalance(paymentLoanAccountID_temp).compareTo(new BigDecimal(BigInteger.ZERO)) <= 0) {

            loanAccountManagement.updateLoanAccountStatus(paymentLoanAccountID_temp, "FULLY PAID");
        } else {

            loanAccountManagement.updateLoanAccountStatus(paymentLoanAccountID_temp, "ACTIVE");
        }

        MainFrame_New.getDashboardPanel().refreshDashboard();
        MainFrame_New.getPaymentPanel().insertPaymentTransaction(getPayment(paymentID_temp));
        return paymentID_temp;
    }

    public void deletePaymentDetails(int paymentID_temp) throws SQLException {

        paymentDataManagement.deletePayment(paymentID_temp);
    }


    // VALIDATOR METHODS ==================================================== //
    private void paymentTitleValidator(String paymentTitle_temp) {

        if (paymentTitle_temp == null || paymentTitle_temp.isBlank()) {

            throw new IllegalArgumentException("Payment title cannot be empty.");
        }
    }

    private void paymentLoanAccountIDValidator(int paymentLoanAccountID_temp) throws SQLException {

        if (paymentLoanAccountID_temp < 200001 && paymentLoanAccountID_temp > 299999) {

            throw new IllegalArgumentException("Invalid loan account ID.");
        }

        if (!loanAccountManagement.getAllLoanAccountID().contains(paymentLoanAccountID_temp)) {

            throw new IllegalArgumentException("Loan ID doesn't exists.");
        }
    }

    private void paymentAmountValidator(BigDecimal paymentAmount_temp) {

        if (paymentAmount_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Amount inputted must be greater than zero.");
        }
    }

    private void paymentMethodValidator(String paymentMethod_temp) {

        if (paymentMethod_temp == null || paymentMethod_temp.isBlank()) {

            throw new IllegalArgumentException("Interest type cannot be blank.");
        }

        if (!paymentMethod_temp.toLowerCase().contains("cash") &&
                !paymentMethod_temp.toLowerCase().contains("bank") &&
                !paymentMethod_temp.toLowerCase().contains("check")
        ) {

            throw new IllegalArgumentException("Chosen payment method is invalid.");
        }
    }

}
