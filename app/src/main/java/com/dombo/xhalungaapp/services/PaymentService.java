/*

package com.dombo.xhalungaapp.services;

import android.app.Activity;
import android.widget.Toast;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.PaymentResult;

import java.util.Date;

public class PaymentService {

    public interface PaymentCallback {
        void onPaymentSuccess(PaymentResult result);
        void onPaymentError(String errorMessage);
        void onPaymentCanceled();
    }

    private DatabaseHelper databaseHelper;

    public PaymentService(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public void processPayment(Activity activity, String paymentMethod, double amount,
                               String orderId, PaymentCallback callback) {

        switch (paymentMethod) {
            case "M-Pesa":
                processMpesaPayment(activity, amount, orderId, callback);
                break;
            case "e-Mola":
                processEMolaPayment(activity, amount, orderId, callback);
                break;
            case "Cartão MB":
                processCardPayment(activity, amount, orderId, callback);
                break;
            case "Dinheiro":
                processCashPayment(activity, amount, orderId, callback);
                break;
            default:
                callback.onPaymentError("Método de pagamento não suportado");
        }
    }

    private void processMpesaPayment(Activity activity, double amount, String orderId,
                                     PaymentCallback callback) {
        // Simular integração com M-Pesa
        Toast.makeText(activity, "Iniciando pagamento via M-Pesa...", Toast.LENGTH_SHORT).show();

        // Simular processamento
        new android.os.Handler().postDelayed(() -> {
            // Em produção, aqui você integraria com a API real do M-Pesa
            boolean paymentSuccess = simulateMpesaPayment(amount);

            if (paymentSuccess) {
                PaymentResult result = new PaymentResult();
                result.setSuccess(true);
                result.setTransactionId("MPESA_" + System.currentTimeMillis());
                result.setAmount(amount);
                result.setPaymentMethod("M-Pesa");
                result.setMessage("Pagamento via M-Pesa realizado com sucesso");
                result.setPaymentDate(new Date());

                // Registrar pagamento no banco de dados
                registerPaymentInDatabase(orderId, "M-Pesa", amount, result.getTransactionId(), "COMPLETED");

                callback.onPaymentSuccess(result);
            } else {
                callback.onPaymentError("Falha no pagamento M-Pesa. Tente novamente.");
            }
        }, 3000);
    }

    private void processEMolaPayment(Activity activity, double amount, String orderId,
                                     PaymentCallback callback) {
        Toast.makeText(activity, "Iniciando pagamento via e-Mola...", Toast.LENGTH_SHORT).show();

        new android.os.Handler().postDelayed(() -> {
            boolean paymentSuccess = simulateEMolaPayment(amount);

            if (paymentSuccess) {
                PaymentResult result = new PaymentResult();
                result.setSuccess(true);
                result.setTransactionId("EMOLA_" + System.currentTimeMillis());
                result.setAmount(amount);
                result.setPaymentMethod("e-Mola");
                result.setMessage("Pagamento via e-Mola realizado com sucesso");
                result.setPaymentDate(new Date());

                registerPaymentInDatabase(orderId, "e-Mola", amount, result.getTransactionId(), "COMPLETED");

                callback.onPaymentSuccess(result);
            } else {
                callback.onPaymentError("Falha no pagamento e-Mola. Tente novamente.");
            }
        }, 3000);
    }

    private void processCardPayment(Activity activity, double amount, String orderId,
                                    PaymentCallback callback) {
        Toast.makeText(activity, "Iniciando pagamento via Cartão MB...", Toast.LENGTH_SHORT).show();

        new android.os.Handler().postDelayed(() -> {
            boolean paymentSuccess = simulateCardPayment(amount);

            if (paymentSuccess) {
                PaymentResult result = new PaymentResult();
                result.setSuccess(true);
                result.setTransactionId("CARD_" + System.currentTimeMillis());
                result.setAmount(amount);
                result.setPaymentMethod("Cartão MB");
                result.setMessage("Pagamento via Cartão MB realizado com sucesso");
                result.setPaymentDate(new Date());

                registerPaymentInDatabase(orderId, "Cartão MB", amount, result.getTransactionId(), "COMPLETED");

                callback.onPaymentSuccess(result);
            } else {
                callback.onPaymentError("Falha no pagamento com cartão. Tente novamente.");
            }
        }, 3000);
    }

    private void processCashPayment(Activity activity, double amount, String orderId,
                                    PaymentCallback callback) {
        // Pagamento em dinheiro - sempre bem-sucedido
        PaymentResult result = new PaymentResult();
        result.setSuccess(true);
        result.setTransactionId("CASH_" + System.currentTimeMillis());
        result.setAmount(amount);
        result.setPaymentMethod("Dinheiro");
        result.setMessage("Pagamento em dinheiro confirmado");
        result.setPaymentDate(new Date());

        registerPaymentInDatabase(orderId, "Dinheiro", amount, result.getTransactionId(), "COMPLETED");

        callback.onPaymentSuccess(result);
    }

    private boolean simulateMpesaPayment(double amount) {
        // Simulação - 90% de chance de sucesso
        return Math.random() > 0.1;
    }

    private boolean simulateEMolaPayment(double amount) {
        // Simulação - 85% de chance de sucesso
        return Math.random() > 0.15;
    }

    private boolean simulateCardPayment(double amount) {
        // Simulação - 95% de chance de sucesso
        return Math.random() > 0.05;
    }

    private void registerPaymentInDatabase(String orderId, String method, double amount, String transactionId, String status) {
        // Em produção, isso seria feito através do DatabaseHelper
        // databaseHelper.addPayment(orderId, method, amount, transactionId, status);

        // Por enquanto, apenas log
        System.out.println("Pagamento registrado: " +
                "Order: " + orderId +
                ", Método: " + method +
                ", Valor: " + amount +
                ", Transação: " + transactionId +
                ", Status: " + status);
    }
}


 */



package com.dombo.xhalungaapp.services;

import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.PaymentResult;
import java.util.Date;

public class PaymentService {
    private DatabaseHelper databaseHelper;

    // Construtor corrigido
    public PaymentService(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public interface PaymentCallback {
        void onPaymentSuccess(PaymentResult result);
        void onPaymentError(String error);
    }

    public void processMpesaPayment(double amount, String phoneNumber, PaymentCallback callback) {
        // Simulação de processamento M-Pesa
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simula processamento

                PaymentResult result = new PaymentResult(true, "MPESA_" + System.currentTimeMillis(),
                        "Pagamento M-Pesa processado com sucesso", amount);
                result.setPaymentMethod("M-Pesa");
                result.setPaymentDate(new Date());

                callback.onPaymentSuccess(result);
            } catch (Exception e) {
                callback.onPaymentError("Erro no processamento M-Pesa: " + e.getMessage());
            }
        }).start();
    }

    public void processEmolaPayment(double amount, String phoneNumber, PaymentCallback callback) {
        // Simulação de processamento e-Mola
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simula processamento

                PaymentResult result = new PaymentResult(true, "EMOLA_" + System.currentTimeMillis(),
                        "Pagamento e-Mola processado com sucesso", amount);
                result.setPaymentMethod("e-Mola");
                result.setPaymentDate(new Date());

                callback.onPaymentSuccess(result);
            } catch (Exception e) {
                callback.onPaymentError("Erro no processamento e-Mola: " + e.getMessage());
            }
        }).start();
    }

    public void processCardPayment(double amount, String cardNumber, PaymentCallback callback) {
        // Simulação de processamento Cartão MB
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simula processamento

                PaymentResult result = new PaymentResult(true, "CARD_" + System.currentTimeMillis(),
                        "Pagamento com Cartão processado com sucesso", amount);
                result.setPaymentMethod("Cartão MB");
                result.setPaymentDate(new Date());

                callback.onPaymentSuccess(result);
            } catch (Exception e) {
                callback.onPaymentError("Erro no processamento do cartão: " + e.getMessage());
            }
        }).start();
    }

    public void processCashPayment(double amount, PaymentCallback callback) {
        // Simulação de processamento em dinheiro
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Simula processamento rápido

                PaymentResult result = new PaymentResult(true, "CASH_" + System.currentTimeMillis(),
                        "Pagamento em dinheiro registrado", amount);
                result.setPaymentMethod("Dinheiro");
                result.setPaymentDate(new Date());

                callback.onPaymentSuccess(result);
            } catch (Exception e) {
                callback.onPaymentError("Erro no registro do pagamento: " + e.getMessage());
            }
        }).start();
    }
}
