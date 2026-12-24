package lk.jiat.wcd.service;

import lk.jiat.wcd.model.Account;
import lk.jiat.wcd.model.Transaction;
import lk.jiat.wcd.model.Transfer;
import lk.jiat.wcd.model.User;
import lk.jiat.wcd.store.DataStore;
import lk.jiat.wcd.util.IdGenerator;
import lk.jiat.wcd.util.PasswordUtil;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BankService {

    private final DataStore store = DataStore.getInstance();

    //    login
    public User auth(String username, String password) throws ServiceException {

        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new ServiceException("Username and Password are required..!");
        }

        User user = store.findUserByUsername(username);

        if (user == null || !PasswordUtil.matches(password, user.getPassword())) {
            throw new ServiceException("Invalid Credentials..!");
        }

        return user;
    }

    //    user's account
    public List<Account> accountsForUser(User user) {
        return store.findAccountsByUser(user.getId());
    }

    //    account's transactions
    public List<Transaction> transactionsForAccount(Account account) {
        return store.findTransactions(account.getAccNo());
    }

    public void deposit(String accNo, BigDecimal amount, String remark) throws ServiceException {

        Account account = store.findAccount(accNo);

        if (account == null) {
            throw new ServiceException("No Account found..!");
        }

        BigDecimal newAccBalance = account.getAccBalance().add(amount);

        account.setAccBalance(newAccBalance);

        store.recordTransaction(new Transaction(
                IdGenerator.nextTransactionId(),
                accNo,
                amount,
                account.getAccBalance(),
                remark,
                Transaction.DEPOSIT,
                LocalDateTime.now()
        ));
    }

    public void withdraw(String accNo, BigDecimal amount, String remark) throws ServiceException {

        Account account = store.findAccount(accNo);

        if (account == null) {
            throw new ServiceException("No Account found..!");
        }

        if (account.getAccBalance().compareTo(amount) < 0) {
            throw new ServiceException("Insufficient account balance..! Available balance: "
                    + account.getAccBalance());
        }

        account.setAccBalance(account.getAccBalance().subtract(amount));

        store.recordTransaction(new Transaction(
                IdGenerator.nextTransactionId(),
                accNo,
                amount,
                account.getAccBalance(),
                remark,
                Transaction.WITHDRAW,
                LocalDateTime.now()
        ));
    }

    public void transfer(Transfer transfer, User currentUser) throws ServiceException {

        if (transfer == null) {
            throw new ServiceException("Transfer Request is empty..!");
        }

        BigDecimal amount = transfer.getAmount();

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ServiceException("Transfer amount must be greater than zero..!");
        }

        String fromAccount = transfer.getFromAccNo();
        String toAccount = transfer.getToAccNo();

        if (fromAccount == null || fromAccount.isBlank()
                || toAccount == null || toAccount.isBlank()) {
            throw new ServiceException("Source and destination accounts are required..!");
        }

        if (fromAccount.equals(toAccount)) {
            throw new ServiceException("Cannot transfer to the same account..!");
        }

        Account from = store.findAccount(fromAccount);
        if (from == null) {
            throw new ServiceException("No Account found..!");
        }

        if (currentUser == null || !from.getUserId().equals(currentUser.getId())) {
            throw new ServiceException("You do not own the source account..!");
        }

        if (from.getAccBalance().compareTo(amount) < 0) {
            throw new ServiceException("Insufficient account balance..! Available balance: "
                    + from.getAccBalance());
        }

        Account to = store.findAccount(toAccount);
        if (to == null) {
            throw new ServiceException("Destination account not found..!");
        }

        from.setAccBalance(from.getAccBalance().subtract(amount));
        to.setAccBalance(to.getAccBalance().add(amount));

        String baseRemark = (transfer.getRemark() == null || transfer.getRemark().isBlank())
                ? null
                : transfer.getRemark().trim();

        store.recordTransaction(new Transaction(
                IdGenerator.nextTransactionId(),
                from.getAccNo(),
                amount,
                from.getAccBalance(),
                baseRemark != null ? baseRemark : "Transfer to " + to.getAccNo(),
                Transaction.TRANSFER,
                LocalDateTime.now()
        ));

        store.recordTransaction(new Transaction(
                IdGenerator.nextTransactionId(),
                to.getAccNo(),
                amount,
                to.getAccBalance(),
                baseRemark != null ? baseRemark : "Transfer from " + from.getAccNo(),
                Transaction.TRANSFER,
                LocalDateTime.now()
        ));
    }
}