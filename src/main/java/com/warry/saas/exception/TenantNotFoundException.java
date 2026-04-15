package com.warry.saas.exception;

public class TenantNotFoundException extends RuntimeException {
    public TenantNotFoundException(String message) { super(message); }
}
