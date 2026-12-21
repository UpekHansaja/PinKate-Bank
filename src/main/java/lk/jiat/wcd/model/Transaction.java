package lk.jiat.wcd.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction implements Serializable {

    public static final String WITHDRAW = "WITHDRAW";
    public static final String DEPOSIT = "DEPOSIT";
    public static final String TRANSFER = "TRANSFER";

    private String id;
    private String accNo;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    private String remark;
    private String type;
    private LocalDateTime timestamp;

    public Transaction() {
    }

    public Transaction(String id, String accNo, BigDecimal amount, BigDecimal balanceAfter, String remark, String type, LocalDateTime timestamp) {
        this.id = id;
        this.accNo = accNo;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.remark = remark;
        this.type = type;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccNo() {
        return accNo;
    }

    public void setAccNo(String accNo) {
        this.accNo = accNo;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public void setBalanceAfter(BigDecimal balanceAfter) {
        this.balanceAfter = balanceAfter;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
