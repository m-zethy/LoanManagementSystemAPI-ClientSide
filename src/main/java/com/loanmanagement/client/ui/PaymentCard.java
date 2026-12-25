package com.loanmanagement.client.ui;


// IMPORT JAVA LIBRARY ======================================================= //
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


// MAIN CLASS ================================================================ //
public class PaymentCard extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private int paymentID;
    private String paymentTitle;
    private int paymenntLoanAccountID;
    private BigDecimal paymentAmount;
    private LocalDateTime paymentDateOfCreation;

    private JPanel informationPanel;

    private JLabel lblTitle;
    private JLabel lblID;
    private JLabel lblLoanAccountID;
    private JLabel lblAmount;
    private JLabel lblDateOfCreation;

    // Action buttons
    private JButton expandButton;

    private boolean selected = false;
    private Runnable selectionAction;

    // Constructor
    public PaymentCard(
            int paymentID,
            String paymentTitle,
            int paymenntLoanAccountID,
            BigDecimal paymentAmount,
            LocalDateTime paymentDateOfCreation
    ) {

        this.paymentID = paymentID;
        this.paymentTitle = paymentTitle;
        this.paymenntLoanAccountID = paymenntLoanAccountID;
        this.paymentAmount = paymentAmount;
        this.paymentDateOfCreation = paymentDateOfCreation;


        setLayout(new BorderLayout(10, 10));

        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        BorderFactory.createEmptyBorder(12, 15, 12, 15)
                )
        );

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        initializeComponents();
        initializeInformation();

        add(informationPanel, BorderLayout.CENTER);

        addSelectionListener(this);
    }

    private void initializeComponents() {

        informationPanel = new JPanel();
        informationPanel.setLayout(new BoxLayout(informationPanel, BoxLayout.Y_AXIS));

        lblTitle = new JLabel(paymentTitle);
        lblTitle.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblID = new JLabel("ID: P" + paymentID);

        lblLoanAccountID = new JLabel("Loan Account ID: L" + paymenntLoanAccountID);

        lblAmount = new JLabel("Amount: " + paymentAmount);

        lblDateOfCreation = new JLabel("Date: " + paymentDateOfCreation);

        expandButton = new JButton("Expand");
    }

    private void initializeInformation() {

        informationPanel.add(lblTitle);
        informationPanel.add(Box.createVerticalStrut(5));

        informationPanel.add(lblID);
        informationPanel.add(lblLoanAccountID);

        informationPanel.add(lblAmount);
        informationPanel.add(lblDateOfCreation);
    }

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

    public int getPaymentCardID() {
        return paymentID;
    }

    public String getPaymentCardTitle() {
        return paymentTitle;
    }
}
