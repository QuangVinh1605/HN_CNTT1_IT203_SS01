package org.example.btvn.bai3;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UserAccountRepositoryImpl implements UserAccountRepository {

    private final Map<String, Double> userBalances = new HashMap<>();

    public UserAccountRepositoryImpl() {
        userBalances.put("U001", 200.0);
        userBalances.put("U002", 50.0);
    }

    @Override
    public double getBalance(String userId) {
        return userBalances.getOrDefault(userId, 0.0);
    }

    @Override
    public void updateBalance(String userId, double newBalance) {
        userBalances.put(userId, newBalance);
        System.out.println("Cập nhật số dư cho " + userId + ": " + newBalance);
    }
}
