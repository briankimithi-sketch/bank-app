package com.gfg.bankapp.controller;

import com.gfg.bankapp.service.BankService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping("/deposit")
    public int deposit(@RequestParam int balance, @RequestParam int amount) {
        return bankService.deposit(balance, amount);
    }

    @GetMapping("/withdraw")
    public int withdraw(@RequestParam int balance, @RequestParam int amount) {
        return bankService.withdraw(balance, amount);
    }
}
