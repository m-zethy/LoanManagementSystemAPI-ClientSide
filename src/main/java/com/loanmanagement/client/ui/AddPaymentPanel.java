package com.loanmanagement.client.ui;


//IMPORT PACKAGES ============================================================ //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.service.LoanService;
import com.loanmanagement.client.service.PaymentService;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;


// IMPORT JAVA LIBRARY (SWING) =============================================== //
import javax.swing.*;
import javax.swing.text.MaskFormatter;


// MAIN CLASS ================================================================ //
public class AddPaymentPanel extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private PaymentAccountPanel paymentAccountPanel;
    private PaymentService paymentService;
    private LoanService loanService;

    private JPanel headerPanel;
    private JPanel paymentDetailsPanel;
    private JPanel footerPanel;

    private JPanel paymentTitle;
    private JPanel paymentLoanAccountID;
    private JPanel paymentAmount;
    private JPanel paymentMethod;

    private JLabel title;
    private JLabel description;

    private JLabel lblTitle;
    private JLabel lblLoanAccountID;
    private JLabel lblAmount;
    private JLabel lblPaymentMethod;

    private JTextField txtTitle;
    private JComboBox<String> cboLoanAccountID;
    private JTextField txtAmount;
    private JComboBox<String> cboPaymentMethod;

    private JButton createAccount;
    private JButton cancelCreation;

    private BorrowerAccountPanel borrowerAccountPanel;
    private LoanAccountPanel loanAccountPanel;
    private DashboardPanel dashboardPanel;


    // CONSTRUCTOR =========================================================== //
    public AddPaymentPanel(PaymentAccountPanel paymentAccountPanel, PaymentService paymentService, LoanService loanService,
                           BorrowerAccountPanel borrowerAccountPanel, LoanAccountPanel loanAccountPanel, DashboardPanel dashboardPanel) {

        try {

            this.dashboardPanel = dashboardPanel;
            this.paymentAccountPanel = paymentAccountPanel;
            this.paymentService = paymentService;
            this.loanService = loanService;

            this.borrowerAccountPanel = borrowerAccountPanel;
            this.loanAccountPanel = loanAccountPanel;

            setLayout(new BorderLayout(10, 15));
            setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            initializeComponents();
            initializeHeader();
            initializeBorrowerDetails();
            initializeFooter();
            initializeEvents();

            add(headerPanel, BorderLayout.NORTH);
            add(paymentDetailsPanel, BorderLayout.CENTER);
            add(footerPanel, BorderLayout.SOUTH);
        } catch (SQLException e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to retrieve loan Account details.", "Data Retrieval Error", JOptionPane.ERROR_MESSAGE);

            Window window = SwingUtilities.getWindowAncestor(this);
            if (window != null) window.dispose();
        }
    }


    // INITIALIZATIONS ======================================================= //
    private void initializeComponents() throws SQLException {

        headerPanel = new JPanel();
        paymentDetailsPanel = new JPanel();
        footerPanel = new JPanel();

        lblTitle = new JLabel("Payment Title:");
        lblLoanAccountID = new JLabel("Loan Account:");
        lblAmount = new JLabel("Amount:");
        lblPaymentMethod = new JLabel("Payment Method:");

        txtTitle = new JTextField(25);

        cboLoanAccountID = new JComboBox<>();
        cboLoanAccountID.addItem("");
        for (String option : loanService.getLoanIdsAndNames()) {
            cboLoanAccountID.addItem(option);
        }

        txtAmount = new JTextField(25);

        cboPaymentMethod = new JComboBox<>(new String[] {"", "CASH", "BANK TRANSFER", "CHECK"});

        createAccount = new JButton("Create Account");
        cancelCreation = new JButton("Cancel");

        title = new JLabel("New Payment");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        description = new JLabel("Fill in the payment's details.");
        description.setFont(new Font("Arial", Font.ITALIC, 15));

        paymentTitle = createInputRow(lblTitle, txtTitle);
        paymentLoanAccountID = createInputRow(lblLoanAccountID, cboLoanAccountID);
        paymentAmount = createInputRow(lblAmount, txtAmount);
        paymentMethod = createInputRow(lblPaymentMethod, cboPaymentMethod);
    }

    private void initializeHeader() {

        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(description);
    }

    private void initializeBorrowerDetails() {

        paymentDetailsPanel.setLayout(
                new BoxLayout(paymentDetailsPanel, BoxLayout.Y_AXIS)
        );

        paymentDetailsPanel.add(paymentTitle);
        paymentDetailsPanel.add(Box.createVerticalStrut(12));

        paymentDetailsPanel.add(paymentLoanAccountID);
        paymentDetailsPanel.add(Box.createVerticalStrut(12));

        paymentDetailsPanel.add(paymentAmount);
        paymentDetailsPanel.add(Box.createVerticalStrut(12));

        paymentDetailsPanel.add(paymentMethod);
    }

    private void initializeFooter() {

        footerPanel.setLayout(
                new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );

        footerPanel.add(cancelCreation);
        footerPanel.add(createAccount);
    }

    public void initializeEvents()  {

        createAccount.addActionListener(e -> {
            try {
                createPayment();
            } catch (JsonProcessingException ex) {
                ex.printStackTrace();
            }
        });

        cancelCreation.addActionListener(e -> closeDialog());
    }


    // CREATE & CLOSE METHODS ================================================ //
    private void createPayment() throws JsonProcessingException {

        String paymentTitle = txtTitle.getText();
        int paymentLoanAccountID = Integer.parseInt(String.valueOf(cboLoanAccountID.getSelectedItem()).split("-")[0].trim().substring(1));
        BigDecimal paymentAmount = new BigDecimal(txtAmount.getText());
        String paymentMethod = String.valueOf(cboPaymentMethod.getSelectedItem());

        // Create account
        paymentAccountPanel.createAccount(
                paymentTitle,
                paymentLoanAccountID,
                paymentAmount,
                paymentMethod
        ).thenAccept(response -> {

            paymentAccountPanel.addPaymentCard(
                    response.getPaymentId(),
                    response.getPaymentTitle(),
                    response.getPaymentLoanId(),
                    response.getPaymentAmount(),
                    response.getPaymentDateOfCreation()
            );

            BigDecimal loanOutstandingBalance = loanAccountPanel.getLoanCardOutstandingBalance(response.getPaymentLoanId());
            System.out.println(loanOutstandingBalance);
            BigDecimal adjustedOB = loanOutstandingBalance.subtract(response.getPaymentAmount());
            System.out.println(adjustedOB);

            if (adjustedOB.compareTo(BigDecimal.ZERO) == 0) {

                loanAccountPanel.updateLoanAccountCardOutstandingBalance(response.getPaymentLoanId(), adjustedOB);
                loanAccountPanel.updateLoanAccountCardStatus(response.getPaymentLoanId(), "FULLY PAID");
            } else {

                loanAccountPanel.updateLoanAccountCardOutstandingBalance(response.getPaymentLoanId(), adjustedOB);
            }

            ArrayList<String> loanStatuses = loanAccountPanel.getSisterLoanStatusByLoanId(response.getPaymentLoanId());

            if (Arrays.stream(loanStatuses.toArray()).allMatch("FULLY PAID"::equals)) {

                borrowerAccountPanel.updateBorrowerCardStatus(loanAccountPanel.getBorrowerIdByLoanId(response.getPaymentLoanId()), "INACTIVE");
            } else {

                borrowerAccountPanel.updateBorrowerCardStatus(loanAccountPanel.getBorrowerIdByLoanId(response.getPaymentLoanId()), "ACTIVE");
            }

            dashboardPanel.refreshDashboard();
        });


        closeDialog();
    }

    private void closeDialog() {

        Window window = SwingUtilities.getWindowAncestor(this);

        if (window != null) {
            window.dispose();
        }
    }


    // HELPER METHODS ======================================================== //
    public JFormattedTextField createMaskedField(String mask) throws ParseException {

        MaskFormatter formatter = new MaskFormatter(mask);

        formatter.setPlaceholderCharacter('_');
        formatter.setAllowsInvalid(false);

        return new JFormattedTextField(formatter);
    }

    private JPanel createInputRow(
            JLabel label, JComponent input) {

        JPanel panel = new JPanel(new BorderLayout(15, 5));

        label.setPreferredSize(new Dimension(120, 30));

        panel.add(label, BorderLayout.WEST);
        panel.add(input, BorderLayout.CENTER);

        panel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 55)
        );

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        return panel;
    }

}
