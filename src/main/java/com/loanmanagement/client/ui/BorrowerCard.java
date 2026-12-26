package com.loanmanagement.client.ui;


// IMPORT JAVA LIBRARY ======================================================= //
import com.loanmanagement.client.service.BorrowerService;
import com.loanmanagement.client.service.LoanService;
import com.loanmanagement.client.service.PaymentService;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import javax.swing.*;

public class BorrowerCard extends JPanel {

    // Borrower information
    private int borrowerID;
    private String fullName;
    private String contactNumber;
    private String emailAddress;
    private String address;
    private String status;
    private int loanCount;

    // Card sections
    private JPanel informationPanel;
    private JPanel actionPanel;

    // Information components
    private JLabel nameLabel;
    private JLabel idLabel;
    private JLabel contactLabel;
    private JLabel loanCountLabel;
    private JLabel statusLabel;

    // Action buttons
    private JButton expandButton;

    private boolean selected = false;
    private Runnable selectionAction;

    private BorrowerService borrowerService;
    private LoanService loanService;
    private PaymentService paymentService;

    // Constructor
    public BorrowerCard(
            int borrowerID,
            String fullName,
            String contactNumber,
            String emailAddress,
            String address,
            String status,
            int loanCount,
            BorrowerService borrowerService,
            LoanService loanService,
            PaymentService paymentService
    ) {

        this.borrowerID = borrowerID;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.emailAddress = emailAddress;
        this.address = address;
        this.status = status;
        this.loanCount = loanCount;
        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.paymentService = paymentService;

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

        nameLabel = new JLabel(fullName);
        nameLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        idLabel = new JLabel("ID: B" + borrowerID);

        contactLabel = new JLabel(
                "Contact: " + contactNumber
        );

        loanCountLabel = new JLabel(
                "Loan Accounts: " + loanCount
        );

        statusLabel = new JLabel(
                "Status: " + status
        );

        expandButton = new JButton("Expand");
    }

    private void initializeInformation() {

        informationPanel.add(nameLabel);
        informationPanel.add(Box.createVerticalStrut(5));

        informationPanel.add(idLabel);
        informationPanel.add(contactLabel);

        informationPanel.add(loanCountLabel);
        informationPanel.add(statusLabel);
    }

    private void initializeActions() {

        actionPanel.add(expandButton);
    }

    private void initializeEvents() {

        expandButton.addActionListener(e -> {

            try {

                ExpandBorrowerCard expandedPanel = new ExpandBorrowerCard(this, this.borrowerService, this.loanService, this.paymentService);

                MainFrame.getTabbedPane().addTab(this.getBorrowerCardName() + " - B" + this.getBorrowerCardID(), expandedPanel);
                MainFrame.getTabbedPane().setSelectedComponent(expandedPanel);
            } catch (SQLException ex) {

                ex.printStackTrace();
            }
        });
    }

    // Select or deselect this borrower card
    private void toggleSelection() {

        setSelected(!selected);
    }

    // Attach selection behavior to the card and its children
    private void addSelectionListener(Component component) {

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

    public void setSelectionAction(Runnable action) {
        this.selectionAction = action;
    }

    public void setSelected(boolean selected) {

        this.selected = selected;

        actionPanel.setVisible(selected);

        if (selected) {

            setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    new Color(50, 120, 220), 2
                            ),
                            BorderFactory.createEmptyBorder(11, 14, 11, 14)
                    )
            );

        } else {

            setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                            BorderFactory.createEmptyBorder(12, 15, 12, 15)
                    )
            );
        }

        revalidate();
        repaint();
    }

    public int getBorrowerCardID() {
        return borrowerID;
    }

    public String getBorrowerCardName() {
        return fullName;
    }

    public void setBorrowerCardStatus(String newStatus_temp) {

        status = newStatus_temp;
        statusLabel.setText("Status: " + status);
    }

    public int getLoanCount() {

        return loanCount;
    }

    public void setLoanCount(int count) {

        this.loanCount = count;
    }

    public void addLoanCount() {loanCount++;}

    public void borrowerCardRefresh() {

        this.revalidate();
        this.repaint();
    }

}
