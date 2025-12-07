package com.mukesh.internSetuBe.exceptions.custom;

public class AccountNotActiveException extends RuntimeException{
    public AccountNotActiveException() {
        super("Account is not Activated. Please verify your email before logging in.");
    }
}
