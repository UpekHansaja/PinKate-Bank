package lk.jiat.wcd.store;

import lk.jiat.wcd.model.Account;
import lk.jiat.wcd.model.Transaction;
import lk.jiat.wcd.model.User;
import lk.jiat.wcd.util.IdGenerator;
import lk.jiat.wcd.util.PasswordUtil;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * In-memory store. Created once per JVM (via AppBootstrapListener) and
 * shared across all requests. Thread-safe enough for a teaching demo.
 */
public class DataStore {

    private static final DataStore INSTANCE = new DataStore();

    public static DataStore getInstance() {
        return INSTANCE;
    }

    private final Map<String, User> usersByUsername = new ConcurrentHashMap<>();
    private final Map<String, Account> accountsByNumber = new ConcurrentHashMap<>();
    private final Map<String, List<Transaction>> txByAccount =
            new ConcurrentHashMap<>();

    private DataStore() {
        seed();
    }

    private void seed() {

        User user1 = new User("1", "buddhima", PasswordUtil.hash("1234"), "buddhima@gmail.com", "0726160898", User.USER);
        User user2 = new User("2", "hiruka", PasswordUtil.hash("xyz"), "hiruka@gmail.com", "0729417853", User.USER);
        User user3 = new User("3", "kehan", PasswordUtil.hash("abcd"), "kehan@gmail.com", "0769854202", User.USER);
        User user4 = new User("4", "admin", PasswordUtil.hash("admin"), "admin@gmail.com", "0740435130", User.ADMIN);

        usersByUsername.put(user1.getUsername(), user1);
        usersByUsername.put(user2.getUsername(), user2);
        usersByUsername.put(user3.getUsername(), user3);
        usersByUsername.put(user4.getUsername(), user4);
        // Accounts
        addAccount(new Account(IdGenerator.nextAccountNumber(), Account.SAVINGS, user1.getId(), new BigDecimal("25000.00"), LocalDateTime.now()));
        addAccount(new Account(IdGenerator.nextAccountNumber(), Account.SAVINGS, user2.getId(), new BigDecimal("250.00"), LocalDateTime.now()));
        addAccount(new Account(IdGenerator.nextAccountNumber(), Account.SAVINGS, user3.getId(), new BigDecimal("400000.00"), LocalDateTime.now()));
        addAccount(new Account(IdGenerator.nextAccountNumber(), Account.SAVINGS, user4.getId(), new BigDecimal("100.00"), LocalDateTime.now()));
    }

    private void addAccount(Account a) {
        accountsByNumber.put(a.getAccNo(), a);
        txByAccount.put(a.getAccNo(), new CopyOnWriteArrayList<>());

        recordTransaction(new Transaction(
                IdGenerator.nextTransactionId(),
                a.getAccNo(),
                a.getAccBalance(),  // amount
                a.getAccBalance(),  // balance after
                "Opening balance",
                Transaction.DEPOSIT,
                a.getOpenedAt()     // account creation time
        ));
    }

    public void recordTransaction(Transaction tx) {
        txByAccount
                .computeIfAbsent(tx.getAccNo(), k -> new CopyOnWriteArrayList<>())
                .add(0, tx); // newest first
    }

    public User findUserByUsername(String username) {
        return usersByUsername.get(username);
    }

    public Account findAccount(String accountNumber) {
        return accountsByNumber.get(accountNumber);
    }

    public List<Account> findAccountsByUser(String userId) {
        return accountsByNumber.values().stream()
                .filter(a -> a.getUserId().equals(userId))
                .sorted(Comparator.comparing(Account::getAccNo))
                .toList();
    }

    public List<Transaction> findTransactions(String accountNumber) {
        return txByAccount.getOrDefault(accountNumber, Collections.emptyList());
    }
}