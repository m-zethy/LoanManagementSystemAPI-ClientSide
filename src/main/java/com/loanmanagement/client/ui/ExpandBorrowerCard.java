package com.loanmanagement.client.ui;


// IMPORT PACKAGES =========================================================== //
import com.loanmanagement.client.service.*;
import com.loanmanagement.client.dto.*;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.time.temporal.ChronoUnit;
import java.util.Objects;


// MAIN CLASS ================================================================ //
public class ExpandBorrowerCard extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel loanAccountListPanel;
    private JPanel footerPanel;


    private JLabel titleLabel;
    private JLabel genderAge;
    private JLabel address;
    private JLabel phoneNo;
    private JLabel email;

    private JLabel ID;
    private JLabel status;
    private JLabel date;

    private JScrollPane scrollPane;

    // Account count
    private JLabel accountCountLabel;
    private JButton addAccountButton;

    private BorrowerResponse borrower;
    private BorrowerService borrowerService;
    private LoanService loanService;
    private PaymentService paymentService;
    private LoanCard selectedLoanAccountCard;


    // CONSTRUCTOR =========================================================== //
    public ExpandBorrowerCard(BorrowerCard card, BorrowerService borrowerService, LoanService loanService, PaymentService paymentService) throws SQLException {

        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.paymentService = paymentService;

        borrower = borrowerService.getBorrowerById(card.getBorrowerCardID());

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();
        initializeExistingLoans();
        initializeEvents();

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void initializeComponents() {

        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));

        loanAccountListPanel = new JPanel();
        loanAccountListPanel.setLayout(new BoxLayout(loanAccountListPanel, BoxLayout.Y_AXIS));

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel(borrower.getBorrowerName());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        int borrowerAge = (int) ChronoUnit.YEARS.between(borrower.getBorrowerBirthday(), LocalDate.now());

        if (borrower.getBorrowerGender() == 'M' || borrower.getBorrowerGender() == 'm') {
            genderAge = new JLabel("Male (" + borrowerAge + ")");
            genderAge.setAlignmentX(Component.LEFT_ALIGNMENT);
        } else if (borrower.getBorrowerGender() == 'F' || borrower.getBorrowerGender() == 'f') {
            genderAge = new JLabel("Female (" + borrowerAge + ")");
            genderAge.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        address = new JLabel(borrower.getBorrowerAddress());
        address.setAlignmentX(Component.LEFT_ALIGNMENT);

        phoneNo = new JLabel(borrower.getBorrowerPhoneNo());
        phoneNo.setAlignmentX(Component.LEFT_ALIGNMENT);

        email = new JLabel(borrower.getBorrowerEmailAddress());
        email.setAlignmentX(Component.LEFT_ALIGNMENT);

        ID = new JLabel("B" + String.valueOf(borrower.getBorrowerId()));
        ID.setFont(new Font("Arial", Font.BOLD, 22));
        ID.setAlignmentX(Component.RIGHT_ALIGNMENT);

        date = new JLabel("Date Created: " + borrower.getBorrowerDateOfCreation());
        date.setAlignmentX(Component.RIGHT_ALIGNMENT);

        status = new JLabel("Status: " + borrower.getBorrowerStatus());
        status.setAlignmentX(Component.RIGHT_ALIGNMENT);

        accountCountLabel = new JLabel("Total Loans: 0");
        addAccountButton = new JButton("Close Tab");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);
        titlePanel.add(genderAge);
        titlePanel.add(address);
        titlePanel.add(phoneNo);
        titlePanel.add(email);

        searchPanel.add(ID);
        searchPanel.add(date);
        searchPanel.add(status);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeBorrowerList() {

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

    private void initializeExistingLoans() {

        HashMap<Integer, LoanResponse> allLoanAccount = loanService.getLoanContainer();

        for (LoanResponse loanAccount : allLoanAccount.values()) {

            if (loanAccount == null) continue;

            if (Objects.equals(loanAccount.getLoanBorrowerId(), borrower.getBorrowerId())) {

                addLoanAccountCard(
                        loanAccount.getLoanId(),
                        loanAccount.getLoanPrincipalAmount(),
                        loanAccount.getLoanDateOfCreation(),
                        loanAccount.getLoanBorrowerId(),
                        loanAccount.getLoanStatus(),
                        loanAccount.getLoanFutureValue()
                );
            }
        }
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            MainFrame.getTabbedPane().remove(this);
        });
    }


    public void addLoanAccountCard(
            int loanAccountID,
            BigDecimal principalAmount,
            LocalDateTime date,
            int borrowerID,
            String status,
            BigDecimal futureValue
    ) {

        LoanCard loanAccountCard = new LoanCard(
                loanAccountID,
                principalAmount,
                date,
                borrowerID,
                status,
                futureValue,
                this.borrowerService,
                this.loanService,
                this.paymentService
        );

        loanAccountListPanel.add(loanAccountCard);
        loanAccountListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        loanAccountListPanel.revalidate();
        loanAccountListPanel.repaint();

        loanAccountCard.setSelectionAction(() -> {
            selectLoanAccountCard(loanAccountCard);
        });
    }

    // Updates the total number of borrower cards
    private void updateAccountCount() {

        int totalLoans = 0;

        for (Component component : loanAccountListPanel.getComponents()) {

            if (component instanceof LoanCard) {
                totalLoans++;
            }
        }

        accountCountLabel.setText(
                "Total Loans: " + totalLoans
        );
    }

    public void selectLoanAccountCard(LoanCard card) {

        if (card == null) {
            return;
        }

        if (selectedLoanAccountCard != null) {
            selectedLoanAccountCard.setSelected(false);
        }

        selectedLoanAccountCard = card;
        selectedLoanAccountCard.setSelected(true);
    }
}
