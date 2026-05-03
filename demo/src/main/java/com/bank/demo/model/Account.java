package com.bank.demo.model;

// Import statements - these tell Java where to find the classes we need
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

/*
 * The @Entity annotation tells Spring:
 * "This class represents a table in your database"
 */
@Entity

/*
 * The @Table annotation specifies the name of the table in MySQL
 * If you don't include this, Spring will create a table named "account"
 */
@Table(name = "accounts")
public class Account {

    /*
     * @Id marks this field as the PRIMARY KEY of the table
     * @GeneratedValue tells MySQL to auto-increment this ID automatically
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * @NotBlank means this field cannot be empty, null, or just spaces
     * message is what will be shown to the user if validation fails
     */
    @NotBlank(message = "Account holder name is required")
    @Column(name = "account_holder_name", nullable = false)
    private String accountHolderName;

    /*
     * @NotNull means this field cannot be null
     * @PositiveOrZero means the value must be 0 or greater (can't be negative)
     */
    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance cannot be negative")
    private Double balance;

    /*
     * This field will store when the account was created
     * We don't need validation because the system sets it automatically
     */
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ===== CONSTRUCTORS =====
    
    /*
     * NO-ARGUMENT CONSTRUCTOR - Required by JPA (Spring's database tool)
     * Even if you don't use it, JPA needs it to work properly
     */
    public Account() {
    }

    /*
     * PARAMETERIZED CONSTRUCTOR - Used when creating a new account
     * Takes the account holder's name and initial deposit amount
     */
    public Account(String accountHolderName, Double initialDeposit) {
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.createdAt = LocalDateTime.now();  // Sets current date & time
    }

    // ===== GETTERS AND SETTERS =====
    
    /*
     * Getters retrieve the value of a field
     * Setters update the value of a field
     * Spring and Thymeleaf need these to work properly
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}