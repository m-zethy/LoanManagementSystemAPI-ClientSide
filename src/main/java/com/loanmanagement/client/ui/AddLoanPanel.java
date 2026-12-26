package com.loanmanagement.client.ui;


// IMPORT PACKAGES =========================================================== //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.service.BorrowerService;
import com.loanmanagement.client.service.LoanService;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.text.NumberFormat;
import javax.swing.*;
import javax.swing.text.NumberFormatter;


// MAIN CLASS ================================================================ //
public class AddLoanPanel extends JPanel {

    // MAIN VARIBLES ========================================================= //
    private BorrowerService borrowerService;
    private LoanAccountPanel loanAccountPanel;

    /*
    NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-PH"));
    NumberFormatter currencyFormatter = new NumberFormatter(currencyFormat);

    NumberFormat percentFormat = NumberFormat.getPercentInstance(Locale.US);
    NumberFormatter percentFormatter = new NumberFormatter(percentFormat);
    */

    private JPanel headerPanel;
    private JPanel loanDetailsPanel;
    private JPanel footerPanel;

    private JPanel borrowerPanel;
    private JPanel principalAmountPanel;
    private JPanel interestTypePanel;
    private JPanel interestRatePanel;
    private JPanel timePanel;

    private JLabel title;
    private JLabel description;

    private JLabel borrower;
    private JLabel principalAmount;
    private JLabel interestType;
    private JLabel interestRate;
    private JLabel time;

    private JComboBox<String> cboBorrower;
    private JTextField txtPrincipalAmount;
    private JComboBox<String> cboInterestType;
    private JTextField txtInterestRate;
    private JTextField txtTime;
    private JComboBox<String> cboTimeUnit;

    private JButton createAccount;
    private JButton cancelCreation;

    private BorrowerAccountPanel borrowerAccountPanel;
    private DashboardPanel dashboardPanel;


    // CONSTRUCTOR =========================================================== //
    public AddLoanPanel(
            LoanAccountPanel loanAccountPanel,
            BorrowerService borrowerService,
            BorrowerAccountPanel borrowerAccountPanel,
            DashboardPanel dashboardPanel
    ) {

        try {

            this.dashboardPanel = dashboardPanel;
            this.borrowerAccountPanel = borrowerAccountPanel;
            this.borrowerService = borrowerService;
            this.loanAccountPanel = loanAccountPanel;

            setLayout(new BorderLayout(10, 15));
            setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            initializeComponents();
            initializeHeader();
            initializeLoanDetails();
            initializeFooter();
            initializeEvents();

            add(headerPanel, BorderLayout.NORTH);
            add(loanDetailsPanel, BorderLayout.CENTER);
            add(footerPanel, BorderLayout.SOUTH);
        } catch (SQLException e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to retrieve borrower details.", "Data Retrieval Error", JOptionPane.ERROR_MESSAGE);

            Window window = SwingUtilities.getWindowAncestor(this);
            if (window != null) window.dispose();
        }
    }


    // INITIALIZATIONS ======================================================= //
    private void initializeComponents() throws SQLException {

        // MAIN COMPONENTS --------------------------------------------------- //
        headerPanel = new JPanel();
        loanDetailsPanel = new JPanel();
        footerPanel = new JPanel();

        // LABELS ------------------------------------------------------------ //
        borrower = new JLabel("Borrower:");
        principalAmount = new JLabel("Principal Amount:");
        interestType = new JLabel("Interest Type:");
        interestRate = new JLabel("Interest Rate:");
        time = new JLabel("Time:");
        time.setPreferredSize(new Dimension(120, 30));

        // INPUT FIELDS ------------------------------------------------------ //
        cboBorrower = new JComboBox<>();
        cboBorrower.addItem("");
        for (String borrower : borrowerService.getBorrowerIdsAndNames()) {
            cboBorrower.addItem(borrower);
        }

        txtPrincipalAmount = new JTextField(25);
        cboInterestType = new JComboBox<>(new String[]{"", "Simple Interest", "Compound Interest"});
        txtInterestRate = new JTextField(25);
        txtTime = new JTextField(10);
        cboTimeUnit = new JComboBox<>(new String[]{"", "Months", "Weeks", "Years"});

        // SUB-PANELS -------------------------------------------------------- //
        borrowerPanel = createInputRow(borrower, cboBorrower);
        principalAmountPanel = createInputRow(principalAmount, txtPrincipalAmount);
        interestTypePanel = createInputRow(interestType, cboInterestType);
        interestRatePanel = createInputRow(interestRate, txtInterestRate);
        timePanel = new JPanel(new BorderLayout(10, 5));

        JPanel timeInputPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        timeInputPanel.add(txtTime);
        timeInputPanel.add(cboTimeUnit);

        timePanel.add(time, BorderLayout.WEST);
        timePanel.add(timeInputPanel, BorderLayout.CENTER);
        timePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        timePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // BUTTONS ----------------------------------------------------------- //
        createAccount = new JButton("Create Account");
        cancelCreation = new JButton("Cancel");

        // FORMATTERS -------------------------------------------------------- //
        /*currencyFormatter.setValueClass(BigDecimal.class);
        currencyFormatter.setAllowsInvalid(true);
        currencyFormatter.setCommitsOnValidEdit(true);

        percentFormat.setMinimumFractionDigits(2);
        percentFormat.setMaximumFractionDigits(2);

        percentFormatter.setValueClass(BigDecimal.class);
        percentFormatter.setAllowsInvalid(true);
        percentFormatter.setCommitsOnValidEdit(true);*/
    }

    private JPanel createInputRow(JLabel label, JComponent input) {

        JPanel panel = new JPanel(new BorderLayout(15, 5));

        label.setPreferredSize(new Dimension(200, 30));

        panel.add(label, BorderLayout.WEST);
        panel.add(input, BorderLayout.CENTER);

        panel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 55)
        );

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        return panel;
    }

    private void initializeHeader() {

        headerPanel.setLayout(
                new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        title = new JLabel("New Loan Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        description = new JLabel("Fill in the loan details.");
        description.setFont(new Font("Arial", Font.ITALIC, 15));

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(description);
    }

    private void initializeLoanDetails() {

        loanDetailsPanel.setLayout(
                new BoxLayout(loanDetailsPanel, BoxLayout.Y_AXIS)
        );

        loanDetailsPanel.add(borrowerPanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(principalAmountPanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(interestTypePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(interestRatePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(timePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));
    }

    private void initializeFooter() {

        footerPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        footerPanel.add(cancelCreation);
        footerPanel.add(createAccount);
    }

    private void initializeEvents() {

        createAccount.addActionListener(e -> {

            try {

                /*txtPrincipalAmount.commitEdit();
                txtInterestRate.commitEdit();*/

                String selectedBorrower = String.valueOf(cboBorrower.getSelectedItem());
                String[] borrowerDetails = selectedBorrower.split("\\s*-\\s*", 2);
                int borrowerID = Integer.parseInt(borrowerDetails[0].trim().substring(1));

                BigDecimal principalAmount = new BigDecimal(txtPrincipalAmount.getText());

                String selectedInterestType = String.valueOf(cboInterestType.getSelectedItem());

                BigDecimal interestRate = new BigDecimal(txtInterestRate.getText());

                BigDecimal time = new BigDecimal(txtTime.getText());

                String timeType = String.valueOf(cboTimeUnit.getSelectedItem());

                loanAccountPanel.createLoan(
                        borrowerID,
                        principalAmount,
                        selectedInterestType,
                        interestRate,
                        time,
                        timeType
                ).thenAccept(response -> {

                    loanAccountPanel.addLoanAccountCard(
                            response.getLoanId(),
                            response.getLoanPrincipalAmount(),
                            response.getLoanDateOfCreation(),
                            response.getLoanBorrowerId(),
                            response.getLoanStatus(),
                            response.getLoanFutureValue()
                    );

                    borrowerAccountPanel.updateBorrowerCardStatus(response.getLoanBorrowerId(), "ACTIVE");
                    borrowerAccountPanel.addLoanCount(response.getLoanBorrowerId());

                    dashboardPanel.refreshDashboard();

                }).exceptionally(exception -> {
                    exception.printStackTrace();
                    return null;
                });

            } catch (JsonProcessingException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Json Processing Error",
                        JOptionPane.ERROR_MESSAGE
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numeric values.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );

            } catch (java.time.format.DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid date using yyyy-MM-dd.",
                        "Invalid Date",
                        JOptionPane.ERROR_MESSAGE
                );

            } /*catch (java.text.ParseException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
                );

            }*/ catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            Window window =
                    SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        });

        cancelCreation.addActionListener(e -> {

            Window window =
                    SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        });
    }
}
