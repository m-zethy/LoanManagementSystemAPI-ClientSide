package com.loanmanagement.client.ui;


// IMPORT JAVA LIBRARY ======================================================= //
import com.loanmanagement.client.service.BorrowerService;
import com.loanmanagement.client.service.LoanService;
import com.loanmanagement.client.service.PaymentService;

import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.swing.*;
import java.sql.SQLException;


// MAIN CLASS ================================================================ //
public class LoanCard extends JPanel {


    // MAIN VARIABLES ======================================================== //
    private int loanAccountID;
    private BigDecimal principalAmount;
    private LocalDateTime date;
    private int borrowerID;
    private String status;
    private BigDecimal futureValue;
    private BigDecimal outstandingBalance;

    private JPanel informationPanel;
    private JPanel actionPanel;

    private JLabel idLabel;
    private JLabel PALabel;
    private JLabel dateLabel;
    private JLabel borrowerIDLabel;
    private JLabel statusLabel;
    private JLabel FVLabel;
    private JLabel outstandingBalanceLabel;

    private JButton expandButton;

    private boolean selected = false;
    private Runnable selectionAction;

    private BorrowerService borrowerService;
    private LoanService loanService;
    private PaymentService paymentService;


    // CONSTRUCTOR =========================================================== //
    public LoanCard(
            int loanAccountID_temp,
            BigDecimal principalAmount_temp,
            LocalDateTime date_temp,
            int borrowerID_temp,
            String status_temp,
            BigDecimal outstandingBalance_temp,
            BorrowerService borrowerService,
            LoanService loanService,
            PaymentService paymentService
    ) {

        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.paymentService = paymentService;

        loanAccountID = loanAccountID_temp;
        principalAmount = principalAmount_temp;
        date = date_temp;
        borrowerID = borrowerID_temp;
        status = status_temp;
        //futureValue = futureValue_temp;
        outstandingBalance = outstandingBalance_temp;

        setLayout(new BorderLayout(10, 10));

        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        BorderFactory.createEmptyBorder(12, 15, 12, 15)
                )
        );

        setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 150)
        );

        initializeComponents();
        initializeInformation();
        initializeActions();
        initializeEvents();

        add(informationPanel, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.EAST);

        // Actions are initially hidden
        actionPanel.setVisible(false);

        // Make the card selectable
        addSelectionListener(this);
    }

    private void initializeComponents() {

        informationPanel = new JPanel();

        informationPanel.setLayout(
                new BoxLayout(informationPanel, BoxLayout.Y_AXIS)
        );

        actionPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
        );

        idLabel = new JLabel("L" + loanAccountID);
        idLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        PALabel = new JLabel(
                "Principal Amount: " + principalAmount
        );

        dateLabel = new JLabel(
                "Date Started: " + date
        );

        borrowerIDLabel = new JLabel(
                "Borrower ID: B" + borrowerID
        );

        statusLabel = new JLabel(
                "Status: " + status
        );

        outstandingBalanceLabel = new JLabel(
                "Outstanding Balance: " + outstandingBalance
        );

        expandButton = new JButton("Expand");
    }

    private void initializeInformation() {

        informationPanel.add(idLabel);
        informationPanel.add(Box.createVerticalStrut(5));

        informationPanel.add(PALabel);
        informationPanel.add(dateLabel);
        informationPanel.add(borrowerIDLabel);
        informationPanel.add(statusLabel);
        informationPanel.add(outstandingBalanceLabel);
    }

    private void initializeActions() {

        actionPanel.add(expandButton);
    }

    private void initializeEvents() {

        expandButton.addActionListener(e -> {

            ExpandLoanCard expandedPanel = null;
            try {
                expandedPanel = new ExpandLoanCard(this, this.borrowerService, this.loanService, this.paymentService);
            } catch (SQLException ex) {
                System.getLogger(LoanCard.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

            MainFrame.getTabbedPane().addTab("L" + this.getLoanAccountCardID(), expandedPanel);
            MainFrame.getTabbedPane().setSelectedComponent(expandedPanel);
        });
    }

    // Attach selection behavior to the card and its children
    private void addSelectionListener(Component component) {

        // Do not attach selection listeners to buttons
        if (component instanceof JButton) {
            return;
        }

        component.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (selectionAction != null) {
                    selectionAction.run();
                }
            }
        });

        if (component instanceof Container) {

            for (Component child :
                    ((Container) component).getComponents()) {

                addSelectionListener(child);
            }
        }
    }

    // Assign selection behavior from the parent panel
    public void setSelectionAction(Runnable action) {
        this.selectionAction = action;
    }

    // Select or deselect this card
    public void setSelected(boolean selected) {

        this.selected = selected;

        actionPanel.setVisible(selected);

        if (selected) {

            setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    new Color(50, 120, 220), 2
                            ),
                            BorderFactory.createEmptyBorder(
                                    11, 14, 11, 14
                            )
                    )
            );

        } else {

            setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    Color.LIGHT_GRAY
                            ),
                            BorderFactory.createEmptyBorder(
                                    12, 15, 12, 15
                            )
                    )
            );
        }

        revalidate();
        repaint();
    }

    public int getLoanAccountCardID() {
        return loanAccountID;
    }

    public int getLoanCardBorrowerId() {

        return borrowerID;
    }

    public String getLoanAccountCardBorrowerID() {
        return String.valueOf(borrowerID);
    }

    public BigDecimal getLoanCardOutstandingBalance() {

        return outstandingBalance;
    }

    public void setLoanAccountCardOutstandingBalance(BigDecimal newOutstandongBalance_temp) {

        outstandingBalance = newOutstandongBalance_temp;
        outstandingBalanceLabel.setText("Outstanding Balance: " + outstandingBalance);
    }

    public void setLoanAccountCardStatus(String newStatus_temp) {

        status = newStatus_temp;
        statusLabel.setText("Status: " + status);
    }

    public String getLoanCardStatus() {

        return status;
    }

    public void loanAccountCardRefresh() {

        this.revalidate();
        this.repaint();
    }

}
