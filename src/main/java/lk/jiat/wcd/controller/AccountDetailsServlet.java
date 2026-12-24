package lk.jiat.wcd.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.wcd.model.Account;
import lk.jiat.wcd.model.User;
import lk.jiat.wcd.service.BankService;
import lk.jiat.wcd.store.DataStore;

import java.io.IOException;

@WebServlet("/accounts/details")
public class AccountDetailsServlet extends HttpServlet {

    private final BankService bankService = new BankService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accNo = req.getParameter("account");
        User user = (User) req.getSession().getAttribute("user");

        Account account = DataStore.getInstance().findAccount(accNo);

        // Ownership check: never reveal another user's account.
        if (account == null
                || !account.getUserId().equals(user.getId())) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "Account not found");
            return;
        }

        req.setAttribute("account", account);
        req.setAttribute("transactions",
                bankService.transactionsForAccount(account));

        req.getRequestDispatcher("/WEB-INF/views/account-details.jsp")
                .forward(req, resp);
    }
}