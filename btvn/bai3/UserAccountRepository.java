package org.example.btvn.bai3;

public interface UserAccountRepository {
    double getBalance(String userId);
    void updateBalance(String userId, double newBalance);
}