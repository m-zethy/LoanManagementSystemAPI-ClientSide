package com.loanmanagement.client;

import com.loanmanagement.client.dto.BorrowerRequest;
import com.loanmanagement.client.http.ApiClient;

import java.time.LocalDate;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.loanmanagement.client.dto.BorrowerResponse;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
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
