package com.mauli_codex.spring.BankingApplicationLAVEL1;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class  serviceLogic implements service {

    @Autowired
    repository repo;

    @Override
    public Account addAccount(Account account) {
        Account ac=repo.save(account);
       return ac;
    }

    @Override
    public Account geAccount(long AccNo) {
        Optional<Account> ac=repo.findById(AccNo);
        if(ac.isEmpty())
        {
            throw new RuntimeException("Account Not Found ");
        }
        else
        {
           return ac.get();
        }
    
    }

    @Override
    public List<Account> getAllAccount(Account account) {

        List<Account> ac=repo.findAll();
       return ac;
    }

    @Override
    public Account depositMoney(long AccNo, double amount) {
        Optional <Account> ac=repo.findById(AccNo);
        if(ac.isEmpty())
        {
            throw new RuntimeException("Account Not Found");

        }
        else
        {
            ac.get();
            double depositBal=ac.get().getAccbalance();
            double deposit=amount+depositBal;
            ac.get().setAccbalance(deposit);
            return repo.save(ac.get());
        }
    }
    

    @Override
    public Account withdrawMoney(long AccNo, double amount) {

        Optional <Account> ac=repo.findById(AccNo);
        if(ac.isEmpty())
        {
            throw new RuntimeException("Account Not Found");

        }
        else
        {
            ac.get();
            double withdrawBal=ac.get().getAccbalance();

            if(withdrawBal<amount
            )
            {
                throw new RuntimeException("Insufficient Balance");
            }
            double withdraw=amount-withdrawBal;
            ac.get().setAccbalance(withdraw);
            return repo.save(ac.get());
        }
    }

    @Override
    public Account deleteAccount(long AccNo) {
        Optional <Account> ac=repo.findById(AccNo);
        if(ac.isEmpty())
        {
            throw new RuntimeException("Account Not Found");

        }
        else
        {
            repo.deleteById(AccNo);
            return ac.get();
        }
    }
    
}
