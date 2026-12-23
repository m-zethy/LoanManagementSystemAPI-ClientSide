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
import com.loanmanagement.client.ui.MainFrame;

import javax.swing.*;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }

}
