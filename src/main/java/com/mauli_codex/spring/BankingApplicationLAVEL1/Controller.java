package com.mauli_codex.spring.BankingApplicationLAVEL1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mauli-codex/spring/bankingApplication")
public class Controller {

    @Autowired
    service sr;

    @PostMapping("/addAcc")
    public Account addAccount(@RequestBody Account acc)
    {
        Account ac=sr.addAccount(acc);
        return ac;
    }

    @GetMapping("/getAcc/{AccNo}")
    public Account geAccount(@PathVariable long AccNo)
    {
        Account ac=sr.geAccount(AccNo);
        return ac;
    }

    @GetMapping("/getAllAcc")
    public List<Account> getAllAcc(@RequestBody Account acc)
    {
        List<Account> ac=sr.getAllAccount(acc);
        return ac;
    }
    @PutMapping("/Withdraw/{AccNo}/{amount}")
    public Account withdraw(@PathVariable long AccNo, @PathVariable Double amount )
    {
        Account ac=sr.withdrawMoney(AccNo, amount);
        return ac;
        

    }
    @PutMapping("/Deposit/{AccNo}/{amount}")
    public Account deposit(@PathVariable long AccNo, @PathVariable Double amount )
    {
        Account ac=sr.depositMoney(AccNo, amount);
        return ac;
        

    }
    @DeleteMapping("/deleteAcc/{AccNo}")
    public String deleteAccount(@PathVariable long AccNo)
    {
        sr.deleteAccount(AccNo);
        return "Account Deleted Successfully";
    }




    
}
