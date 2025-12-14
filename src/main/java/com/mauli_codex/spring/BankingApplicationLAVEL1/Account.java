package com.mauli_codex.spring.BankingApplicationLAVEL1;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="Account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long AccNo;
    @Column
    private String AccHolderName;
    @Column
    private Double Accbalance;

    public Account(String AccHolderName, Double Accbalance) {
        this.AccHolderName = AccHolderName;
        this.Accbalance = Accbalance;
    }

    public Account(String AccHolderName, long AccNo, Double Accbalance) {
        this.AccHolderName = AccHolderName;
        this.AccNo = AccNo;
        this.Accbalance = Accbalance;
    }

    public Account() {
    }

    public long getAccNo() {
        return AccNo;
    }

    public void setAccNo(long AccNo) {
        this.AccNo = AccNo;
    }

    public String getAccHolderName() {
        return AccHolderName;
    }

    public void setAccHolderName(String AccHolderName) {
        this.AccHolderName = AccHolderName;
    }

    public Double getAccbalance() {
        return Accbalance;
    }

    public void setAccbalance(Double Accbalance) {
        this.Accbalance = Accbalance;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Account{");
        sb.append("AccNo=").append(AccNo);
        sb.append(", AccHolderName=").append(AccHolderName);
        sb.append(", Accbalance=").append(Accbalance);
        sb.append('}');
        return sb.toString();
    }
    
    
}
