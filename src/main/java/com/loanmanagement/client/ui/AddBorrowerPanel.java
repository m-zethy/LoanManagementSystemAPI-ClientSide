package com.loanmanagement.client.ui;


// IMPORT JAVA LIBRARY ======================================================= //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.loanmanagement.client.ui.BorrowerAccountPanel;

import java.awt.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


// IMPORT JAVA LIBRARY (SWING) =============================================== //
import javax.swing.*;
import javax.swing.text.MaskFormatter;


// MAIN CLASS ================================================================ //
public class AddBorrowerPanel extends JPanel {

    // MAIN VARIABLES ======================================================== //
    private BorrowerAccountPanel borrowerAccountPanel;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private MaskFormatter formatter;

    private JPanel headerPanel;
    private JPanel borrowerDetailsPanel;
    private JPanel footerPanel;

    private JPanel borrowerName;
    private JPanel borrowerAge;
    private JPanel borrowerGender;
    private JPanel borrowerAddress;
    private JPanel borrowerPhoneNo;
    private JPanel borrowerEmailAddress;

    private JLabel title;
    private JLabel description;

    private JLabel name;
    private JLabel age;
    private JLabel gender;
    private JLabel address;
    private JLabel phoneNo;
    private JLabel emailAddress;

    private JTextField txtName;
    private JFormattedTextField txtBirthday;
    private JRadioButton radBtnMale;
    private JRadioButton radBtnFemale;
    private JTextArea txtAddress;
    private JFormattedTextField txtPhoneNo;
    private JTextField txtEmailAddress;

    private ButtonGroup radioGroup;

    private JButton createAccount;
    private JButton cancelCreation;

    private DashboardPanel dashboardPanel;


    // CONSTRUCTOR =========================================================== //
    public AddBorrowerPanel(BorrowerAccountPanel borrowerAccountPanel, DashboardPanel dashboardPanel) {

        if (borrowerAccountPanel == null) {

            throw new IllegalArgumentException("Borrower account panel cannot be null.");
        }

        this.dashboardPanel = dashboardPanel;
        this.borrowerAccountPanel = borrowerAccountPanel;

        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerDetails();
        initializeFooter();
        initializeEvents();

        add(headerPanel, BorderLayout.NORTH);
        add(borrowerDetailsPanel, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }


    // INITIALIZATIONS ======================================================= //
    private void initializeComponents() {

        headerPanel = new JPanel();
        borrowerDetailsPanel = new JPanel();
        footerPanel = new JPanel();

        name = new JLabel("Full Name:");
        age = new JLabel("Date Of Birth:");
        gender = new JLabel("Gender:");
        address = new JLabel("Home Address:");
        phoneNo = new JLabel("Phone Number:");
        emailAddress = new JLabel("Email Address:");

        try {

            txtBirthday = createMaskedField("####-##-##");
            txtPhoneNo = createMaskedField("+## (###) ### ####");
        } catch (ParseException e) {

            e.printStackTrace();
        }

        txtName = new JTextField(25);
        txtAddress = new JTextArea(3, 25);
        txtEmailAddress = new JTextField(25);

        radBtnMale = new JRadioButton("Male");
        radBtnMale.setActionCommand("M");
        radBtnFemale = new JRadioButton("Female");
        radBtnFemale.setActionCommand("F");

        radioGroup = new ButtonGroup();
        radioGroup.add(radBtnMale);
        radioGroup.add(radBtnFemale);

        createAccount = new JButton("Create Account");
        cancelCreation = new JButton("Cancel");

        title = new JLabel("New Borrower Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        description = new JLabel("Fill in the borrower's details.");
        description.setFont(new Font("Arial", Font.ITALIC, 15));

        borrowerName = createInputRow(name, txtName);
        borrowerAge = createInputRow(age, txtBirthday);

        borrowerAddress = createInputRow(
                address, new JScrollPane(txtAddress)
        );

        borrowerPhoneNo = createInputRow(phoneNo, txtPhoneNo);

        borrowerEmailAddress = createInputRow(
                emailAddress, txtEmailAddress
        );

        borrowerGender = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        borrowerGender.add(gender);
        borrowerGender.add(radBtnMale);
        borrowerGender.add(radBtnFemale);
    }

    private void initializeHeader() {

        headerPanel.setLayout(
                new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(description);
    }

    private void initializeBorrowerDetails() {

        borrowerDetailsPanel.setLayout(
                new BoxLayout(borrowerDetailsPanel, BoxLayout.Y_AXIS)
        );

        borrowerDetailsPanel.add(borrowerName);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerAge);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerGender.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        borrowerGender.setAlignmentX(Component.LEFT_ALIGNMENT);

        borrowerDetailsPanel.add(borrowerGender);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerAddress);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerPhoneNo);
        borrowerDetailsPanel.add(Box.createVerticalStrut(12));

        borrowerDetailsPanel.add(borrowerEmailAddress);
    }

    private void initializeFooter() {

        footerPanel.setLayout(
                new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );

        footerPanel.add(cancelCreation);
        footerPanel.add(createAccount);
    }

    public void initializeEvents() {

        createAccount.addActionListener(e -> createBorrower());

        cancelCreation.addActionListener(e -> closeDialog());
    }


    // CREATE & CLOSE METHODS ================================================ //
    private void createBorrower() {

        try {

            txtBirthday.commitEdit();
            txtPhoneNo.commitEdit();

            String name = txtName.getText().trim();
            LocalDate birthday = LocalDate.parse(txtBirthday.getText().trim(), dateFormatter);

            char gender = '\0';
            ButtonModel selected = radioGroup.getSelection();
            if (selected != null) {

                gender = selected.getActionCommand().charAt(0);
            }

            String address = txtAddress.getText().trim();
            String phoneNo = txtPhoneNo.getText().trim();
            String emailAddress = txtEmailAddress.getText().trim();

            System.out.println(name);
            System.out.println(birthday);
            System.out.println(gender);
            System.out.println(address);
            System.out.println(phoneNo);
            System.out.println(emailAddress);

            // Create account
            borrowerAccountPanel.createBorrower(
                    name,
                    birthday,
                    gender,
                    address,
                    phoneNo,
                    emailAddress
            ).thenAccept(response -> {

                borrowerAccountPanel.addBorrowerCard(
                        response.getBorrowerId(),
                        response.getBorrowerName(),
                        response.getBorrowerPhoneNo(),
                        response.getBorrowerEmailAddress(),
                        response.getBorrowerAddress(),
                        response.getBorrowerStatus(),
                        0
                );

                dashboardPanel.refreshDashboard();
            });

            closeDialog();

        } catch (JsonProcessingException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Json Processing Error.",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Illegal Argument Exception Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (ParseException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "An error occurred while creating the borrower account:\n"
                            + ex.getMessage(),
                    "Parse Exception Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "An error occurred while creating the borrower account:\n"
                            + ex.getMessage(),
                    "General Exception Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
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
