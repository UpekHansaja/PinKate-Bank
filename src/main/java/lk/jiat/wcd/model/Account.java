package lk.jiat.wcd.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account implements Serializable {

    public static final String SAVINGS = "SAVINGS";
    public static final String CURRENT = "CURRENT";

    private String accNo;
    private String accType;
    private String userId;
    private BigDecimal accBalance;
    private LocalDateTime openedAt;

    public Account() {
    }

    public Account(String accNo, String accType, String userId, BigDecimal accBalance, LocalDateTime openedAt) {
        this.accNo = accNo;
        this.accType = accType;
        this.userId = userId;
        this.accBalance = accBalance;
        this.openedAt = openedAt;
    }

    public String getAccNo() {
        return accNo;
    }

    public void setAccNo(String accNo) {
        this.accNo = accNo;
    }

    public String getAccType() {
        return accType;
    }

    public void setAccType(String accType) {
        this.accType = accType;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public BigDecimal getAccBalance() {
        return accBalance;
    }

    public void setAccBalance(BigDecimal accBalance) {
        this.accBalance = accBalance;
    }

    public LocalDateTime getOpenedAt() {
        return openedAt;
    }

    public void setOpenedAt(LocalDateTime openedAt) {
        this.openedAt = openedAt;
    }
}
