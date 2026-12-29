package com.demo.upimesh.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
//.
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    private String vpa;

    @Column(nullable = false)
    private String holderName;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @JsonIgnore
    @Column(length = 64)
    private String pinHash;

    @Version
    private Long version;

    public Account() {}

    public Account(String vpa, String holderName,
                   BigDecimal balance) {
        this(vpa, holderName, balance, null);
    }

    public Account(String vpa, String holderName,
                   BigDecimal balance, String pinHash) {
        this.vpa = vpa;
        this.holderName = holderName;
        this.balance = balance;
        this.pinHash = pinHash;
    }

    public String getVpa() { return vpa; }
    public void setVpa(String vpa) { this.vpa = vpa; }

    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getPinHash() { return pinHash; }
    public void setPinHash(String pinHash) {
        this.pinHash = pinHash;
    }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}