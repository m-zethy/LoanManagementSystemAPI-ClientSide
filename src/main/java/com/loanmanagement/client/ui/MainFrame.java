package com.loanmanagement.client.ui;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import ManagementClasses.*;
import java.awt.Window;
import java.sql.SQLException;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {

    private static JTabbedPane tabbedPane;

    // Management Classes
    private BorrowerManagement borrowerManagement;
    private LoanAccountManagement loanAccountManagement;
    private PaymentsManagement paymentsManagement;

    //Panel (GUI) Classes
    private static DashboardPanel dashboardPanel;
    private static BorrowerAccountPanel borrowerAccountPanel;
    private static LoanAccountPanel loanAccountPanel;
    private static PaymentAccountPanel paymentAccountPanel;

    public MainFrame() {

        initializeManagementClasses();

        initializeFrame();
        initializeComponents();
        addComponents();
    }

    private void initializeManagementClasses() {

        borrowerManagement = new BorrowerManagement();
        loanAccountManagement = new LoanAccountManagement();
        paymentsManagement = new PaymentsManagement();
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

            dashboardPanel =  new DashboardPanel(borrowerManagement, loanAccountManagement, paymentsManagement);
            borrowerAccountPanel = new BorrowerAccountPanel();
            loanAccountPanel = new LoanAccountPanel();
            paymentAccountPanel = new PaymentAccountPanel();
            tabbedPane.addTab("Dashboard", dashboardPanel);
            tabbedPane.addTab("Borrower Accounts", borrowerAccountPanel);
            tabbedPane.addTab("Loan Accounts", loanAccountPanel);
            tabbedPane.addTab("Payment Transactions", paymentAccountPanel);
        } catch (SQLException e) {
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
