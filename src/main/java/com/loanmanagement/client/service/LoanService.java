package ManagementClasses;


// IMPORT PACKAGES =========================================================== //
import GUI.LoanAccountPanel_New;
import DomainClasses.BorrowerDetails;
import DomainClasses.LoanAccountDetails;
import DataStorageClasses.BorrowerDataManagement;
import DataStorageClasses.LoanAccountDataManagement;
package com.loanmanagement.client.service;


// IMPORT JAVA LIBRARY ======================================================= //
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;



// MAIN CLASS ================================================================ //
public class LoanAccountManagement {


    // MAIN VARIABLES ======================================================== //
    private final BorrowerDataManagement borrowerDataManagement;
    private final BorrowerManagement borrowerManagement;
    private final LoanAccountDataManagement loanAccountDataManagement;
    private PaymentsManagement paymentsManagement;
    private LoanCalculator calculator;


    // CONSTRUCTOR =========================================================== //
    public LoanAccountManagement() {

        borrowerDataManagement = new BorrowerDataManagement();
        borrowerManagement = new BorrowerManagement();
        loanAccountDataManagement = new LoanAccountDataManagement();
    }


    // GETTER METHODS ======================================================== //
    public HashMap<Integer, LoanAccountDetails> getAllLoanAccounts() throws SQLException {

        return loanAccountDataManagement.getLoanAccountsDatabase();
    }

    public LoanAccountDetails getLoanAccount(int loanAccountID_temp) throws SQLException {

        return loanAccountDataManagement.getLoanAccount(loanAccountID_temp);
    }

    public BigDecimal getLoanAccountCurrentOutandingBalance(int loanAccountID_temp) throws SQLException {

        paymentsManagement = new PaymentsManagement();

        BigDecimal futureValue = getLoanAccountFutureValue(loanAccountID_temp);
        BigDecimal paymentSum = paymentsManagement.getPaymentSum(loanAccountID_temp);

        if (paymentSum == null) return futureValue;

        return futureValue.subtract(paymentSum);
    }

    public ArrayList<String> getLoanAccountAllBorrowerIDAndNames() throws SQLException {

        ArrayList<String> listContainer = new ArrayList<>();
        HashMap<Integer, BorrowerDetails> borrowerContainer = borrowerDataManagement.getBorrowersDatabase();

        for (BorrowerDetails borrower : borrowerContainer.values()) {

            if (borrower == null) continue;

            String option = "B" + borrower.getBorrowerID() + " - " + borrower.getBorrowerName();
            listContainer.add(option);
        }

        return listContainer;
    }

    public List<Integer> getAllLoanAccountID() throws SQLException {

        List<Integer> listContainer = new ArrayList<>();
        HashMap<Integer, LoanAccountDetails> loanAccountContainer = loanAccountDataManagement.getLoanAccountsDatabase();

        for (LoanAccountDetails loanAccount : loanAccountContainer.values()) {

            if (loanAccount == null) continue;

            int option = loanAccount.getLoanAccountID();
            listContainer.add(option);
        }

        return listContainer;
    }

    public String getLoanAccountStatus(int loanAccountID) throws SQLException {

        LoanAccountDetails loanAccount = loanAccountDataManagement.getLoanAccount(loanAccountID);

        return loanAccount.getLoanAccountLoanStatus();
    }

    public LocalDateTime getLoanAccountDateOfCreation(int loanAccountID) throws SQLException {

        LoanAccountDetails loanAccount = loanAccountDataManagement.getLoanAccount(loanAccountID);

        return loanAccount.getLoanAccountDateOfcreation();
    }

    public BigDecimal getLoanAccountFutureValue(int loanAccountID) throws SQLException {

        LoanAccountDetails loanAccount = loanAccountDataManagement.getLoanAccount(loanAccountID);

        String loanAccountInterestType = loanAccount.getLoanAccountInterestType();
        BigDecimal loanAccountPrincipalAmount = loanAccount.getLoanAccountPrincipalAmount();
        BigDecimal loanAccountInterestRate = loanAccount.getLoanAccountInterestRate();
        BigDecimal loanAccountNumberInYears = loanAccount.getLoanAccountNumberInYears();

        calculator = new LoanCalculator();

        BigDecimal loanAccountFutureValue;
        if (loanAccountInterestType.toLowerCase().contains("simple")) {

            loanAccountFutureValue = calculator.calculateSimpleInterestFV(
                    loanAccountPrincipalAmount,
                    loanAccountInterestRate,
                    loanAccountNumberInYears
            );
        } else if (loanAccountInterestType.toLowerCase().contains("compound")) {

            loanAccountFutureValue = calculator.calculateCompoundInterestFV(
                    loanAccountPrincipalAmount,
                    loanAccountInterestRate,
                    loanAccountNumberInYears
            );
        } else throw new SQLException("Failed to retrieve proper interest type.");

        return loanAccountFutureValue;
    }


    // CREATE & DELETE METHODS =============================================== //
    public int createLoanAccount(
            int loanAccountBorrowerID_temp,
            BigDecimal loanAccountPrincipalAmount_temp,
            String loanAccountInterestType_temp_parameter,
            BigDecimal loanAccountInterestRate_temp_parameter,
            BigDecimal loanAccountTimeNumber_temp,
            String loanAccountTimeType_temp
    ) throws SQLException {

        calculator = new LoanCalculator();

        BigDecimal loanAccountNumberInYears_temp = null;
        if (loanAccountTimeType_temp.toLowerCase().trim().contains("week")) {

            loanAccountNumberInYears_temp = (loanAccountTimeNumber_temp.multiply(
                    new BigDecimal("365").divide(new BigDecimal("52"))
            )).divide(new BigDecimal("365"));
        } else if (loanAccountTimeType_temp.toLowerCase().trim().contains("month")) {

            loanAccountNumberInYears_temp = (loanAccountTimeNumber_temp.multiply(
                    new BigDecimal("365").divide(new BigDecimal("12"))
            )).divide(new BigDecimal("365"));
        } else if (loanAccountTimeType_temp.toLowerCase().trim().contains("year")) {

            loanAccountNumberInYears_temp = loanAccountTimeNumber_temp;
        } else throw new IllegalArgumentException("Invalid time unit.");

        BigDecimal loanAccountInterestRate_temp = loanAccountInterestRate_temp_parameter.divide(new BigDecimal("100"));

        loanAccountBorrowerIDValidator(loanAccountBorrowerID_temp);
        loanAccountPrincipalAmountValidator(loanAccountPrincipalAmount_temp);
        loanAccountInterestTypeValidator(loanAccountInterestType_temp_parameter);
        loanAccountInterestRateValidator(loanAccountInterestRate_temp);
        loanAccountTimeNumberValidator(loanAccountTimeNumber_temp);
        loanAccountTimeTypeValidator(loanAccountTimeType_temp);

        String loanAccountInterestType_temp;
        if (loanAccountInterestType_temp_parameter.toLowerCase().contains("simple")) {

            loanAccountInterestType_temp = "SIMPLE";
        } else if (loanAccountInterestType_temp_parameter.toLowerCase().contains("compound")) {

            loanAccountInterestType_temp = "COMPOUND";
        } else throw new IllegalArgumentException("Interest type is not under option.");

        int loanAccountID_temp = loanAccountDataManagement.insertLoanAccount(
                loanAccountBorrowerID_temp,
                loanAccountPrincipalAmount_temp,
                loanAccountInterestType_temp,
                loanAccountInterestRate_temp,
                loanAccountNumberInYears_temp
        );

        borrowerManagement.updateBorrowerStatus(loanAccountBorrowerID_temp, "ACTIVE");
        MainFrame_New.getDashboardPanel().refreshDashboard();
        return loanAccountID_temp;
    }

    public void deleteLoanAccountDetails(int loanAccountID_temp) throws SQLException {

        loanAccountDataManagement.deleteLoanAccount(loanAccountID_temp);
    }


    // UPDATE METHODS ======================================================== //
    public void updateLoanAccountStatus(int loanAccountID_temp, String newLoanAccountStatus) throws SQLException {

        loanAccountDataManagement.updateLoanAccountStatus(loanAccountID_temp, newLoanAccountStatus);

        loanAccountStatusValidator(newLoanAccountStatus);
        MainFrame_New.getLoanAccountPanel().updateLoanAccountCardStatus(loanAccountID_temp, newLoanAccountStatus);
    }

    public void setLoanAccountStatus(int loanAccountID_temp, String newLoanAccountStatus) throws SQLException {

        loanAccountDataManagement.updateLoanAccountStatus(loanAccountID_temp, newLoanAccountStatus);
    }

    public void updateLoanAccountOutstandingBalance(int loanAccountID_temp) throws SQLException {

        BigDecimal newLoanAccountOutstandingBalance = getLoanAccountCurrentOutandingBalance(loanAccountID_temp);

        MainFrame_New.getLoanAccountPanel().updateLoanAccountCardOutstandingBalance(loanAccountID_temp, newLoanAccountOutstandingBalance);
    }


    // VALIDATOR (HELPER) METHODS ============================================ //
    private void loanAccountBorrowerIDValidator(int loanAccountBorrowerID_temp) throws SQLException {

        if (loanAccountBorrowerID_temp < 100001 && loanAccountBorrowerID_temp > 199999) {

            throw new IllegalArgumentException("Invalid borrower id.");
        }

        if (!borrowerManagement.getAllBorrowerID().contains(loanAccountBorrowerID_temp)) {

            throw new IllegalArgumentException("Borrower ID does not exists.");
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
