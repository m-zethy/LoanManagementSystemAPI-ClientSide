package com.loanmanagement.client.ui;


// IMPORT PACKAGES =========================================================== //
import com.loanmanagement.client.service.LoanService;
import com.loanmanagement.client.service.PaymentService;
import com.loanmanagement.client.ui.AddBorrowerPanel;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.service.BorrowerService;
import com.loanmanagement.client.dto.BorrowerRequest;
import com.loanmanagement.client.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.HashMap;
import java.time.LocalDate;
import java.sql.SQLException;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ================================================================ //
public class BorrowerAccountPanel extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private HashMap<Integer, BorrowerCard> allBorrowerCards;

    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel borrowerListPanel;
    private JPanel footerPanel;

    private JLabel titleLabel;
    private JTextField searchField;

    private JScrollPane scrollPane;

    private JLabel accountCountLabel;
    private JButton addAccountButton;

    private BorrowerService borrowerService;
    private LoanService loanService;
    private PaymentService paymentService;
    private BorrowerCard selectedBorrowerCard;

    private DashboardPanel dashboardPanel;


    // CONSTRUCTOR =========================================================== //
    public BorrowerAccountPanel() {}

    public BorrowerAccountPanel(
            BorrowerService borrowerService,
            LoanService loanService,
            PaymentService paymentService,
            DashboardPanel dashboardPanel) {

        this.dashboardPanel = dashboardPanel;
        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.paymentService = paymentService;
        allBorrowerCards = new HashMap<>();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();
        initializeExistingBorrowers();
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

        borrowerListPanel = new JPanel();

        borrowerListPanel.setLayout(
                new BoxLayout(borrowerListPanel, BoxLayout.Y_AXIS)
        );

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("Borrower Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText(
                "Search by borrower ID or name"
        );

        accountCountLabel = new JLabel("Total Borrowers: 0");
        addAccountButton = new JButton("+ Add Borrower");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeBorrowerList() {

        scrollPane = new JScrollPane(borrowerListPanel);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        borrowerListPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }

    private void initializeExistingBorrowers() {

        borrowerService.initializeBorrowerContainer().thenRun(() -> SwingUtilities.invokeLater(() -> {

            HashMap<Integer, BorrowerResponse> allBorrowers = borrowerService.getBorrowerContainer();

            if (allBorrowers.isEmpty()) System.out.println("EMPTY");
            else System.out.println("NOT EMPTY");

            for (BorrowerResponse borrower : allBorrowers.values()) {

                if (borrower == null) continue;

                addBorrowerCard(
                        borrower.getBorrowerId(),
                        borrower.getBorrowerName(),
                        borrower.getBorrowerPhoneNo(),
                        borrower.getBorrowerEmailAddress(),
                        borrower.getBorrowerAddress(),
                        borrower.getBorrowerStatus(),
                        loanService.getLoanStatusesByBorrowerId(borrower.getBorrowerId()).size()
                );
            }

            dashboardPanel.refreshDashboard();
        })).exceptionally(exception -> {
            exception.printStackTrace();
            return null;
        });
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

            dialog.add(new AddBorrowerPanel(this, this.dashboardPanel));
            dialog.setVisible(true);
        });

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        searchBorrower();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        searchBorrower();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        searchBorrower();
                    }
                }
        );
    }

    private void searchBorrower() {

        String searchText = searchField.getText().trim().toLowerCase();

        borrowerListPanel.removeAll();

        if (searchText.isBlank()) {

            for (BorrowerCard card : allBorrowerCards.values()) {

                borrowerListPanel.add(card);
                borrowerListPanel.add(Box.createVerticalStrut(10));
            }
        } else {

            for (BorrowerCard card : allBorrowerCards.values()) {

                if (String.valueOf(card.getBorrowerCardID()).trim().toLowerCase().contains(searchText) ||
                        card.getBorrowerCardName().trim().toLowerCase().contains(searchText)) {

                    borrowerListPanel.add(card);
                    borrowerListPanel.add(Box.createVerticalStrut(10));
                }
            }
        }

        borrowerListPanel.revalidate();
        borrowerListPanel.repaint();
    }


    // CREATE METHODS ======================================================== //
    public CompletableFuture<BorrowerResponse> createBorrower(
            String borrowerName_temp,
            LocalDate borrowerBirthday,
            char borrowerGender_temp,
            String borrowerAddress_temp,
            String borrowerPhoneNo_temp,
            String borrowerEmailAddress_temp
    ) throws JsonProcessingException {

        return borrowerService.createBorrower(
                borrowerName_temp,
                borrowerBirthday,
                borrowerGender_temp,
                borrowerAddress_temp,
                borrowerPhoneNo_temp,
                borrowerEmailAddress_temp
        ).thenApply(response -> {

            return response;
        });
    }

    public void addBorrowerCard(
            int borrowerID,
            String fullName,
            String contactNumber,
            String emailAddress,
            String address,
            String status,
            int loanCount
    ) {

        BorrowerCard borrowerCard = new BorrowerCard(
                borrowerID,
                fullName,
                contactNumber,
                emailAddress,
                address,
                status,
                loanCount,
                this.borrowerService,
                this.loanService,
                this.paymentService
        );

        borrowerListPanel.add(borrowerCard);
        borrowerListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        borrowerListPanel.revalidate();
        borrowerListPanel.repaint();

        borrowerCard.setSelectionAction(() -> {
            selectBorrowerCard(borrowerCard);
        });

        allBorrowerCards.put(borrowerID, borrowerCard);
    }


    // UPDATE METHODS ======================================================== //
    private void updateAccountCount() {

        int totalBorrowers = 0;

        for (Component component : borrowerListPanel.getComponents()) {

            if (component instanceof BorrowerCard) {
                totalBorrowers++;
            }
        }

        accountCountLabel.setText(
                "Total Borrowers: " + totalBorrowers
        );
    }

    public void updateBorrowerCardStatus(int borrowerID_temp, String newStatus_temp) {

        BorrowerCard borrowerCard = allBorrowerCards.get(borrowerID_temp);

        borrowerCard.setBorrowerCardStatus(newStatus_temp);
        borrowerCard.borrowerCardRefresh();
    }

    public void updateBorrowerCardLoanCount(int borrowerId, int newCount) {

        BorrowerCard card = allBorrowerCards.get(borrowerId);

        card.setLoanCount(newCount);
        card.borrowerCardRefresh();
    }

    public int getBorrowerCardLoanCOunt(int borrowerId) {

        return allBorrowerCards.get(borrowerId).getLoanCount();
    }

    public void addLoanCount(int borrowerId) {

        BorrowerCard card = allBorrowerCards.get(borrowerId);

        card.addLoanCount();
        card.borrowerCardRefresh();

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
