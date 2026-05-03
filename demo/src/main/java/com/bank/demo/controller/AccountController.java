package com.bank.demo.controller;

import com.bank.demo.model.Account;
import com.bank.demo.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // Display all accounts (Home page)
    @GetMapping
    public String listAccounts(Model model) {
        List<Account> accounts = accountService.getAllAccounts();
        model.addAttribute("accounts", accounts);
        model.addAttribute("totalAccounts", accounts.size());
        return "account-list";
    }

    // Show form to create new account
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("account", new Account());
        return "account-form";
    }

    // Process create account form
    @PostMapping("/new")
    public String createAccount(@ModelAttribute Account account, 
                                RedirectAttributes redirectAttributes) {
        try {
            accountService.createAccount(account);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Account created successfully for: " + account.getAccountHolderName());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error creating account: " + e.getMessage());
        }
        return "redirect:/accounts";
    }

    // Show deposit form
    @GetMapping("/{id}/deposit")
    public String showDepositForm(@PathVariable Long id, Model model) {
        model.addAttribute("accountId", id);
        model.addAttribute("transactionType", "Deposit");
        return "transaction-form";
    }

    // Process deposit
    @PostMapping("/{id}/deposit")
    public String deposit(@PathVariable Long id, 
                          @RequestParam Double amount,
                          RedirectAttributes redirectAttributes) {
        try {
            Account updatedAccount = accountService.deposit(id, amount);
            redirectAttributes.addFlashAttribute("successMessage", 
                String.format("Deposited $%.2f successfully! New balance: $%.2f", 
                amount, updatedAccount.getBalance()));
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Deposit failed: " + e.getMessage());
        }
        return "redirect:/accounts";
    }

    // Show withdraw form
    @GetMapping("/{id}/withdraw")
    public String showWithdrawForm(@PathVariable Long id, Model model) {
        model.addAttribute("accountId", id);
        model.addAttribute("transactionType", "Withdraw");
        return "transaction-form";
    }

    // Process withdraw
    @PostMapping("/{id}/withdraw")
    public String withdraw(@PathVariable Long id, 
                           @RequestParam Double amount,
                           RedirectAttributes redirectAttributes) {
        try {
            Account updatedAccount = accountService.withdraw(id, amount);
            redirectAttributes.addFlashAttribute("successMessage", 
                String.format("Withdrew $%.2f successfully! New balance: $%.2f", 
                amount, updatedAccount.getBalance()));
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Withdrawal failed: " + e.getMessage());
        }
        return "redirect:/accounts";
    }

    // Show balance inquiry
    @GetMapping("/{id}/balance")
    public String showBalance(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Double balance = accountService.checkBalance(id);
            Account account = accountService.getAccountById(id).orElse(null);
            model.addAttribute("balance", balance);
            model.addAttribute("accountName", account != null ? account.getAccountHolderName() : "Unknown");
            model.addAttribute("accountId", id);
            return "balance-inquiry";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/accounts";
        }
    }

    // Delete account
    @PostMapping("/{id}/delete")
    public String deleteAccount(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Account account = accountService.getAccountById(id).orElse(null);
            accountService.deleteAccount(id);
            String accountName = account != null ? account.getAccountHolderName() : "Account";
            redirectAttributes.addFlashAttribute("successMessage", 
                accountName + " has been deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error deleting account: " + e.getMessage());
        }
        return "redirect:/accounts";
    }
}