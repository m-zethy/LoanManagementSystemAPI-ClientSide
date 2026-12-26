package com.loanmanagement.client.ui;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.service.BorrowerService;
import com.loanmanagement.client.service.LoanService;
import com.loanmanagement.client.service.PaymentService;

import java.awt.Window;
import java.sql.SQLException;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {

    private static JTabbedPane tabbedPane;

    // Management Classes
    private BorrowerService borrowerService;
    private LoanService loanService;
    private PaymentService paymentService;

    //Panel (GUI) Classes
    private static DashboardPanel dashboardPanel;
    private static BorrowerAccountPanel borrowerAccountPanel;
    private static LoanAccountPanel loanAccountPanel;
    private static PaymentAccountPanel paymentAccountPanel;

    public MainFrame(BorrowerService borrowerService, LoanService loanService, PaymentService paymentService) {

        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.paymentService = paymentService;

        initializeFrame();
        initializeComponents();
        addComponents();
    }

    private void initializeFrame() {

        setTitle("Loaning Management System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1366, 768);

        setMinimumSize(new Dimension(1024, 700));

        setLocationRelativeTo(null);
    }

    private void initializeComponents() {

        tabbedPane = new JTabbedPane();
    }

    private void addComponents() {

        try {

            dashboardPanel =  new DashboardPanel(borrowerService, loanService, paymentService);
            borrowerAccountPanel = new BorrowerAccountPanel(borrowerService, loanService, paymentService, dashboardPanel);
            loanAccountPanel = new LoanAccountPanel(loanService, borrowerService, paymentService, dashboardPanel, borrowerAccountPanel);
            paymentAccountPanel = new PaymentAccountPanel(paymentService, loanService, borrowerAccountPanel, loanAccountPanel, dashboardPanel);

            tabbedPane.addTab("Dashboard", dashboardPanel);
            tabbedPane.addTab("Borrower Accounts", borrowerAccountPanel);
            tabbedPane.addTab("Loan Accounts", loanAccountPanel);
            tabbedPane.addTab("Payment Transactions", paymentAccountPanel);
        }
        catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        add(tabbedPane);
    }

    public static JTabbedPane getTabbedPane() {

        return tabbedPane;
    }

    public static BorrowerAccountPanel getBorrowerAccountPanel() {

        return borrowerAccountPanel;
    }

    public static LoanAccountPanel getLoanAccountPanel() {

        return loanAccountPanel;
    }

    public static PaymentAccountPanel getPaymentPanel() {

        return paymentAccountPanel;
    }

    public static DashboardPanel getDashboardPanel() {

        return dashboardPanel;
    }

}
