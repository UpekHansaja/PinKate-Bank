package lk.jiat.wcd.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.wcd.model.Transfer;
import lk.jiat.wcd.model.User;
import lk.jiat.wcd.service.BankService;
import lk.jiat.wcd.service.ServiceException;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {

    private final BankService bankService = new BankService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        req.setAttribute("accounts", bankService.accountsForUser(user));
        req.getRequestDispatcher("/WEB-INF/views/transfer.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        req.setAttribute("accounts", bankService.accountsForUser(user));

        Transfer tr = new Transfer();
        tr.setFromAccNo(req.getParameter("fromAccount"));
        tr.setToAccNo(req.getParameter("toAccount"));
        tr.setRemark(req.getParameter("remark"));

        try {
            tr.setAmount(new BigDecimal(req.getParameter("amount").trim()));
            bankService.transfer(tr, user);

            req.getSession().setAttribute("flash",
                    "Transferred " + tr.getAmount() + " from "
                            + tr.getFromAccNo() + " to " + tr.getToAccNo());
            resp.sendRedirect(req.getContextPath() + "/dashboard");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Amount must be a number..!");
            req.getRequestDispatcher("/WEB-INF/views/transfer.jsp")
                    .forward(req, resp);
        } catch (ServiceException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/transfer.jsp")
                    .forward(req, resp);
        }
    }
}