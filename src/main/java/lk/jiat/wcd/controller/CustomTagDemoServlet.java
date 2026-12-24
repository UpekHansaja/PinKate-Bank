package lk.jiat.wcd.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.wcd.model.Transaction;
import lk.jiat.wcd.util.IdGenerator;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@WebServlet("/custom-tag-demo")
public class CustomTagDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("depositTx", new Transaction(
                IdGenerator.nextTransactionId(),
                "AC-100001",
                new BigDecimal("5000.00"),
                new BigDecimal("30000.00"),
                "Salary credit",
                Transaction.DEPOSIT,
                LocalDateTime.now()));

        req.setAttribute("withdrawTx", new Transaction(
                IdGenerator.nextTransactionId(),
                "AC-100001",
                new BigDecimal("1000.00"),
                new BigDecimal("29000.00"),
                "ATM withdrawal",
                Transaction.WITHDRAW,
                LocalDateTime.now()));

        req.setAttribute("transferTx", new Transaction(
                IdGenerator.nextTransactionId(),
                "AC-100001",
                new BigDecimal("500.00"),
                new BigDecimal("28500.00"),
                "Transfer to AC-100002",
                Transaction.TRANSFER,
                LocalDateTime.now()));

        req.getRequestDispatcher("/custom-tag.jsp")
                .forward(req, resp);
    }
}