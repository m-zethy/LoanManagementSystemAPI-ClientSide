package com.loanmanagement.client.ui;


// IMPORT PACKAGES =========================================================== //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.service.*;
import com.loanmanagement.client.dto.*;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDate;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ================================================================ //
public class PaymentAccountPanel extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private ArrayList<PaymentCard> allPaymentCard;

    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel paymentListPanel;
    private JPanel footerPanel;

    private JLabel titleLabel;
    private JTextField searchField;

    private JScrollPane scrollPane;

    private JLabel accountCountLabel;
    private JButton addAccountButton;

    private LoanService loanService;
    private PaymentService paymentService;
    private BorrowerCard selectedBorrowerCard;

    private BorrowerAccountPanel borrowerAccountPanel;
    private LoanAccountPanel loanAccountPanel;
    private DashboardPanel dashboardPanel;


    // CONSTRUCTOR =========================================================== //
    public PaymentAccountPanel(
            PaymentService paymentService,
            LoanService loanService,
            BorrowerAccountPanel borrowerAccountPanel,
            LoanAccountPanel loanAccountPanel,
            DashboardPanel dashboardPanel
    ) {

        this.dashboardPanel = dashboardPanel;
        this.loanService = loanService;
        this.paymentService = paymentService;
        this.borrowerAccountPanel = borrowerAccountPanel;
        this.loanAccountPanel =loanAccountPanel;
        allPaymentCard = new ArrayList<>();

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
    private void initializeComponents() {

        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        paymentListPanel = new JPanel();

        paymentListPanel.setLayout(
                new BoxLayout(paymentListPanel, BoxLayout.Y_AXIS)
        );

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("Payment Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText(
                "Search by payment ID or title"
        );

        accountCountLabel = new JLabel("Total Payments: 0");
        addAccountButton = new JButton("+ Add Payment");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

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

    private void initializeExistingPayments() {

        paymentService.initializeLoanContainer().thenRun(() -> SwingUtilities.invokeLater(() -> {

            HashMap<Integer, PaymentResponse> allPayments = paymentService.getPaymentContainer();

            for (PaymentResponse payment : allPayments.values()) {

                if (payment == null) continue;

                addPaymentCard(
                        payment.getPaymentId(),
                        payment.getPaymentTitle(),
                        payment.getPaymentLoanId(),
                        payment.getPaymentAmount(),
                        payment.getPaymentDateOfCreation()
                );
            }

            dashboardPanel.refreshDashboard();
        }));
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            JDialog dialog = new JDialog(
                    SwingUtilities.getWindowAncestor(this),
                    "Add Borrower Account",
                    Dialog.ModalityType.APPLICATION_MODAL
            );

            dialog.setSize(700, 600);
            dialog.setLocationRelativeTo(this);

            dialog.add(new AddPaymentPanel(this, this.paymentService, this.loanService, this.borrowerAccountPanel, this.loanAccountPanel, this.dashboardPanel));
            dialog.setVisible(true);
        });

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        searchPayment();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        searchPayment();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        searchPayment();
                    }
                }
        );
    }

    private void searchPayment() {

        String searchText = searchField.getText().trim().toLowerCase();

        paymentListPanel.removeAll();

        if (searchText.isBlank()) {

            for (PaymentCard card : allPaymentCard) {

                paymentListPanel.add(card);
                paymentListPanel.add(Box.createVerticalStrut(10));
            }
        } else {

            for (PaymentCard card : allPaymentCard) {

                if (String.valueOf(card.getPaymentCardID()).trim().toLowerCase().contains(searchText) ||
                        card.getPaymentCardTitle().trim().toLowerCase().contains(searchText)) {

                    paymentListPanel.add(card);
                    paymentListPanel.add(Box.createVerticalStrut(10));
                }
            }
        }

        paymentListPanel.revalidate();
        paymentListPanel.repaint();
    }


    // CREATE METHODS ======================================================== //
    public CompletableFuture<PaymentResponse> createAccount(
            String paymentTitle_temp,
            int paymentloanAccountID_temp,
            BigDecimal paymentAmount_temp,
            String paymentMethod_temp
    ) throws JsonProcessingException  {

        return paymentService.createPayment(
                paymentTitle_temp,
                paymentloanAccountID_temp,
                paymentAmount_temp,
                paymentMethod_temp
        ).thenApply(response -> {

            return response;
        });
    }

    public void addPaymentCard(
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

        allPaymentCard.add(paymentCard);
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

    public void insertPaymentTransaction(PaymentResponse payment) throws SQLException {

        MainFrame.getDashboardPanel().insertNewPaymentTransaction(payment);
    }


    // HELPER METHODS ======================================================== //
    public void selectBorrowerCard(BorrowerCard card) {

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
