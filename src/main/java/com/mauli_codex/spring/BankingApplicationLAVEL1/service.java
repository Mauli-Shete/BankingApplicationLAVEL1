package com.mauli_codex.spring.BankingApplicationLAVEL1;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface  service {

   public Account addAccount(Account account);
   public Account geAccount(long AccNo);
   public List<Account> getAllAccount(Account account);
   public Account depositMoney(long AccNo,double amount);
   public Account withdrawMoney(long AccNo,double amount);
   public Account deleteAccount(long AccNo);
   
    





    
}
