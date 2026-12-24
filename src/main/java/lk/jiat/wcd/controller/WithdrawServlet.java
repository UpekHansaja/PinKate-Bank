package lk.jiat.wcd.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.wcd.service.BankService;
import lk.jiat.wcd.service.ServiceException;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/accounts/withdraw")
public class WithdrawServlet extends HttpServlet {

    private final BankService bankService = new BankService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("account", req.getParameter("account"));
        req.getRequestDispatcher("/WEB-INF/views/withdraw.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accNo = req.getParameter("account");
        try {
            BigDecimal amount = new BigDecimal(req.getParameter("amount").trim());
            bankService.withdraw(accNo, amount, req.getParameter("remark"));
            req.getSession().setAttribute("flash",
                    "Withdrawn " + amount + " from " + accNo);
            resp.sendRedirect(req.getContextPath()
                    + "/accounts/details?account=" + accNo);
        } catch (NumberFormatException e) {
            error(req, resp, accNo, "Amount must be a number..!");
        } catch (ServiceException e) {
            error(req, resp, accNo, e.getMessage());
        }
    }

    private void error(HttpServletRequest req, HttpServletResponse resp,
                       String accNo, String message)
            throws ServletException, IOException {
        req.setAttribute("error", message);
        req.setAttribute("account", accNo);
        req.getRequestDispatcher("/WEB-INF/views/withdraw.jsp")
                .forward(req, resp);
    }
}