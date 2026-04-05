package org.example.btvn.bai3;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InventoryRepositoryImpl implements InventoryRepository {

    private final Map<String, Integer> foodStocks = new HashMap<>();
    private final Map<String, Double> foodPrices = new HashMap<>();

    public InventoryRepositoryImpl() {
        foodStocks.put("F001", 10);
        foodPrices.put("F001", 50.0);
        foodStocks.put("F002", 5);
        foodPrices.put("F002", 75.0);
    }

    @Override
    public int getStock(String foodId) {
        return foodStocks.getOrDefault(foodId, 0);
    }

    @Override
    public double getPrice(String foodId) {
        return foodPrices.getOrDefault(foodId, 0.0);
    }

    @Override
    public void updateStock(String foodId, int newQuantity) {
        foodStocks.put(foodId, newQuantity);
        System.out.println("Cập nhật kho: " + foodId + ", số lượng mới: " + newQuantity);
    }
}
