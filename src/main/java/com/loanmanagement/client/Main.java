package com.loanmanagement.client;

import com.loanmanagement.client.http.ApiClient;

import java.io.IOException;

import com.loanmanagement.client.http.BorrowerApi;
import com.loanmanagement.client.http.LoanApi;
import com.loanmanagement.client.http.PaymentApi;
import com.loanmanagement.client.service.BorrowerService;
import com.loanmanagement.client.service.LoanService;
import com.loanmanagement.client.service.PaymentService;
import com.loanmanagement.client.ui.MainFrame;

import javax.swing.*;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        ApiClient apiClient = new ApiClient();

        BorrowerApi borrowerApi = new BorrowerApi(apiClient);
        LoanApi loanApi = new LoanApi(apiClient);
        PaymentApi paymentApi = new PaymentApi(apiClient);

        BorrowerService borrowerService = new BorrowerService(borrowerApi);
        LoanService loanService = new LoanService(loanApi);
        PaymentService paymentService = new PaymentService(paymentApi);

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame(borrowerService, loanService, paymentService);
            mainFrame.setVisible(true);
        });
    }

}
