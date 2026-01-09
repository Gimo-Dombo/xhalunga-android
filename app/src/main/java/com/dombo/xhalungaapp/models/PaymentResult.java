/*
package com.dombo.xhalungaapp.models;

public class PaymentResult {
    private boolean success;
    private String transactionId;
    private String message;
    private double amount;

    public PaymentResult(boolean success, String transactionId, String message, double amount) {
        this.success = success;
        this.transactionId = transactionId;
        this.message = message;
        this.amount = amount;
    }

    // Getters e Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}

 */


package com.dombo.xhalungaapp.models;

import java.util.Date;

public class PaymentResult {
    private boolean success;
    private String transactionId;
    private String message;
    private double amount;
    private String paymentMethod;
    private Date paymentDate;

    // Construtor atualizado
    public PaymentResult(boolean success, String transactionId, String message, double amount) {
        this.success = success;
        this.transactionId = transactionId;
        this.message = message;
        this.amount = amount;
        this.paymentDate = new Date();
    }

    // Construtor vazio para casos especiais
    public PaymentResult() {
        this.paymentDate = new Date();
    }

    // Getters e Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public Date getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }
}