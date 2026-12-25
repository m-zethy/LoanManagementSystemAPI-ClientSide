package com.loanmanagement.client.ui;


// IMPORT PACKAGES =========================================================== //
import com.loanmanagement.client.service.*;
import com.loanmanagement.client.dto.*;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;


// MAIN CLASS ================================================================ //
public class ExpandLoanCard extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel paymentListPanel;
    private JPanel footerPanel;

    private JLabel titleLabel;
    private JLabel borrowerID;
    private JLabel interestType;
    private JLabel interestRate;
    private JLabel dateOfCreation;

    private JLabel futureValue;
    private JLabel outStandingBalance;
    private JLabel status;

    private JScrollPane scrollPane;

    private JLabel accountCountLabel;
    private JButton addAccountButton;

    private BorrowerService borrowerService;
    private LoanResponse loan;
    private LoanService loanService;
    private PaymentService paymentService;
    private PaymentCard selectedBorrowerCard;


    // CONSTRUCTOR =========================================================== //
    public ExpandLoanCard(LoanCard card, BorrowerService borrowerService, LoanService loanService, PaymentService paymentService) throws SQLException {

        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.paymentService = paymentService;

        loan = loanService.getLoanById(card.getLoanAccountCardID());

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();
        initializeExistingPayments();
        initializeEvents();

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }


    // INITIALIZATIONS ======================================================= //
    private void initializeComponents() throws SQLException {

        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));

        paymentListPanel = new JPanel();
        paymentListPanel.setLayout(new BoxLayout(paymentListPanel, BoxLayout.Y_AXIS));

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("L" + loan.getLoanId());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        borrowerID = new JLabel("B" + loan.getLoanBorrowerId() + " - " + borrowerService.getBorrowerById(loan.getLoanBorrowerId()).getBorrowerName());
        borrowerID.setAlignmentX(Component.LEFT_ALIGNMENT);

        interestType = new JLabel("Interest Type: " + loan.getLoanInterestType());
        interestType.setAlignmentX(Component.LEFT_ALIGNMENT);

        interestRate = new JLabel("Interest Rate: " + loan.getLoanInterestRate().multiply(new BigDecimal("100")));
        interestRate.setAlignmentX(Component.LEFT_ALIGNMENT);

        dateOfCreation = new JLabel("Date Started: " + loan.getLoanDateOfCreation());
        dateOfCreation.setAlignmentX(Component.LEFT_ALIGNMENT);

        futureValue = new JLabel(String.valueOf(loan.getLoanFutureValue()));
        futureValue.setFont(new Font("Arial", Font.BOLD, 22));
        futureValue.setAlignmentX(Component.RIGHT_ALIGNMENT);

        outStandingBalance = new JLabel("Remaining Balance: " + loan.getLoanOutstandingBalance());
        outStandingBalance.setAlignmentX(Component.RIGHT_ALIGNMENT);

        status = new JLabel("Status: " + loan.getLoanStatus());
        status.setAlignmentX(Component.RIGHT_ALIGNMENT);

        accountCountLabel = new JLabel("Total Loans: 0");
        addAccountButton = new JButton("Close Tab");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);
        titlePanel.add(borrowerID);
        titlePanel.add(interestType);
        titlePanel.add(interestRate);
        titlePanel.add(dateOfCreation);

        searchPanel.add(futureValue);
        searchPanel.add(outStandingBalance);
        searchPanel.add(status);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeBorrowerList() {

        scrollPane = new JScrollPane(paymentListPanel);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        paymentListPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }

    private void initializeExistingPayments() throws SQLException {

        HashMap<Integer, PaymentResponse> allPayments = paymentService.getPaymentContainer();

        for (PaymentResponse payment : allPayments.values()) {

            if (payment == null) continue;

            if (Objects.equals(payment.getPaymentLoanId(), loan.getLoanId())) {

                addPaymentCard(
                        payment.getPaymentId(),
                        payment.getPaymentTitle(),
                        payment.getPaymentLoanId(),
                        payment.getPaymentAmount(),
                        payment.getPaymentDateOfCreation()
                );
            }
        }
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            MainFrame.getTabbedPane().remove(this);
        });
    }

    private void addPaymentCard(
            int paymentID,
            String paymentTitle,
            int paymentLoanAccountID,
            BigDecimal paymentAmount,
            LocalDateTime paymentDateOfCreation
    ) {

        PaymentCard paymentCard = new PaymentCard(
                paymentID,
                paymentTitle,
                paymentLoanAccountID,
                paymentAmount,
                paymentDateOfCreation
        );

        paymentListPanel.add(paymentCard);
        paymentListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        paymentListPanel.revalidate();
        paymentListPanel.repaint();
    }


    // UPDATE METHODS ======================================================== //
    private void updateAccountCount() {

        int totalBorrowers = 0;

        for (Component component : paymentListPanel.getComponents()) {

            if (component instanceof BorrowerCard) {
                totalBorrowers++;
            }
        }

        accountCountLabel.setText(
                "Total Borrowers: " + totalBorrowers
        );
    }


    // HELPER METHODS ======================================================== //
    public void selectBorrowerCard(PaymentCard card) {

        if (card == null) {
            return;
        }

        if (selectedBorrowerCard != null) {
            selectedBorrowerCard.setSelected(false);
        }

        selectedBorrowerCard = card;
        selectedBorrowerCard.setSelected(true);
    }
}
