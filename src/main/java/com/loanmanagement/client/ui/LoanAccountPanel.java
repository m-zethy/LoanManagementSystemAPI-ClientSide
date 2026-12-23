package com.loanmanagement.client.ui;


// IMPORT PACKAGES =========================================================== //
import ManagementClasses.*;
import DomainClasses.*;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.event.*;
import java.time.LocalDateTime;
import java.util.HashMap;


// MAIN CLASS ================================================================ //
public class LoanAccountPanel extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private HashMap<Integer, LoanAccountCard> allLoanAccountCards;

    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel loanAccountListPanel;
    private JPanel footerPanel;

    private JLabel titleLabel;
    private JTextField searchField;

    private JScrollPane scrollPane;

    private JLabel accountCountLabel;
    private JButton addAccountButton;

    public LoanAccountManagement loanAccountManagement;
    private LoanAccountCard selectedLoanAccountCard;


    // CONSTRUCTOR =========================================================== //
    public LoanAccountPanel() throws SQLException {

        loanAccountManagement = new LoanAccountManagement();
        allLoanAccountCards = new HashMap<>();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeLoanAccountList();
        initializefooterPanel();
        initializeExistingLoanAccounts();
        initializeEvents();

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }


    // INITIALIZATIONS ======================================================= //
    private void initializeComponents() {

        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        loanAccountListPanel = new JPanel();
        loanAccountListPanel.setLayout(new BoxLayout(loanAccountListPanel, BoxLayout.Y_AXIS));

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("Loan Account Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText("Search by loan account ID");

        accountCountLabel = new JLabel("Total Loan Accounts: 0");
        addAccountButton = new JButton("+ Add Loan Account");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeLoanAccountList() {

        scrollPane = new JScrollPane(loanAccountListPanel);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        loanAccountListPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }

    private void initializeExistingLoanAccounts() throws SQLException {

        HashMap<Integer, LoanAccountDetails> allLoanAccount = loanAccountManagement.getAllLoanAccounts();

        for (LoanAccountDetails loanAccount : allLoanAccount.values()) {

            if (loanAccount == null) continue;

            if (loanAccountManagement.getLoanAccountCurrentOutandingBalance(loanAccount.getLoanAccountID()).compareTo(BigDecimal.ZERO) <= 0) {

                loanAccountManagement.setLoanAccountStatus(loanAccount.getLoanAccountID(), "FULLY PAID");

                addLoanAccountCard(
                        loanAccount.getLoanAccountID(),
                        loanAccount.getLoanAccountPrincipalAmount(),
                        loanAccount.getLoanAccountDateOfcreation(),
                        loanAccount.getLoanAccountBorrowerID(),
                        "FULLY PAID",
                        loanAccountManagement.getLoanAccountCurrentOutandingBalance(loanAccount.getLoanAccountID())
                );
            } else {

                addLoanAccountCard(
                        loanAccount.getLoanAccountID(),
                        loanAccount.getLoanAccountPrincipalAmount(),
                        loanAccount.getLoanAccountDateOfcreation(),
                        loanAccount.getLoanAccountBorrowerID(),
                        loanAccount.getLoanAccountLoanStatus(),
                        loanAccountManagement.getLoanAccountCurrentOutandingBalance(loanAccount.getLoanAccountID())
                );
            }
        }
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            JDialog dialog = new JDialog(
                    SwingUtilities.getWindowAncestor(this),
                    "Add Loan Account",
                    Dialog.ModalityType.APPLICATION_MODAL
            );

            dialog.setSize(700, 600);
            dialog.setLocationRelativeTo(this);

            dialog.add(new AddLoanAccountPanel_New(this));
            dialog.setVisible(true);
        });

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        searchLoanAccount();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        searchLoanAccount();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        searchLoanAccount();
                    }
                }
        );
    }

    private void searchLoanAccount() {

        String searchText = searchField.getText().trim().toLowerCase();

        loanAccountListPanel.removeAll();

        if (searchText.isBlank()) {

            for (LoanAccountCard card : allLoanAccountCards.values()) {

                loanAccountListPanel.add(card);
                loanAccountListPanel.add(Box.createVerticalStrut(10));
            }
        } else {

            for (LoanAccountCard card : allLoanAccountCards.values()) {

                if (String.valueOf(card.getLoanAccountCardID()).trim().toLowerCase().contains(searchText) ||
                        card.getLoanAccountCardBorrowerID().trim().toLowerCase().contains(searchText)) {

                    loanAccountListPanel.add(card);
                    loanAccountListPanel.add(Box.createVerticalStrut(10));
                }
            }
        }

        loanAccountListPanel.revalidate();
        loanAccountListPanel.repaint();
    }


    // CREATE METHODS ======================================================== //
    public void createAccount(
            int loanAccountBorrowerID_temp,
            BigDecimal loanAccountPrincipalAmount_temp,
            String loanAccountInterestType_temp,
            BigDecimal loanAccountInterestRate_temp,
            BigDecimal loanAccountTimeNumber_temp,
            String loanAccountTimeType_temp
    ) throws SQLException {

        int loanAccountID_temp =
                loanAccountManagement.createLoanAccount(
                        loanAccountBorrowerID_temp,
                        loanAccountPrincipalAmount_temp,
                        loanAccountInterestType_temp,
                        loanAccountInterestRate_temp,
                        loanAccountTimeNumber_temp,
                        loanAccountTimeType_temp
                );

        addLoanAccountCard(
                loanAccountID_temp,
                loanAccountPrincipalAmount_temp,
                loanAccountManagement.getLoanAccountDateOfCreation(loanAccountID_temp),
                loanAccountBorrowerID_temp,
                loanAccountManagement.getLoanAccountStatus(loanAccountID_temp),
                loanAccountManagement.getLoanAccountFutureValue(loanAccountID_temp)
        );
    }

    public void addLoanAccountCard(
            int loanAccountID,
            BigDecimal principalAmount,
            LocalDateTime date,
            int borrowerID,
            String status,
            BigDecimal futureValue
    ) throws SQLException {


        LoanAccountCard loanAccountCard = new LoanAccountCard(
                loanAccountID,
                principalAmount,
                date,
                borrowerID,
                status,
                futureValue

        );

        loanAccountListPanel.add(loanAccountCard);
        loanAccountListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        loanAccountListPanel.revalidate();
        loanAccountListPanel.repaint();

        loanAccountCard.setSelectionAction(() -> {
            selectLoanAccountCard(loanAccountCard);
        });

        allLoanAccountCards.put(loanAccountID, loanAccountCard);
    }


    // UPDATE METHODS ======================================================== //
    private void updateAccountCount() {

        int totalLoanAccount = 0;

        for (Component component : loanAccountListPanel.getComponents()) {

            if (component instanceof LoanAccountCard) {
                totalLoanAccount++;
            }
        }

        accountCountLabel.setText(
                "Total Loan Accounts: " + totalLoanAccount
        );
    }

    public void updateLoanAccountCardOutstandingBalance(int loanAccountID_temp, BigDecimal newLoanAccountOutstandingBalance) {

        LoanAccountCard loanAccountCard = allLoanAccountCards.get(loanAccountID_temp);

        loanAccountCard.setLoanAccountCardOutstandingBalance(newLoanAccountOutstandingBalance);
        loanAccountCard.loanAccountCardRefresh();
    }

    public void updateLoanAccountCardStatus(int loanAccountID_temp, String newStatus_temp) {

        LoanAccountCard loanAccountCard = allLoanAccountCards.get(loanAccountID_temp);

        loanAccountCard.setLoanAccountCardStatus(newStatus_temp);
        loanAccountCard.loanAccountCardRefresh();
    }


    // HELEPER METHODS  ====================================================== //
    public void selectLoanAccountCard(LoanAccountCard card) {

        if (selectedLoanAccountCard != null) {
            selectedLoanAccountCard.setSelected(false);
        }

        selectedLoanAccountCard = card;

        if (selectedLoanAccountCard != null) {
            selectedLoanAccountCard.setSelected(true);
        }
    }
}
