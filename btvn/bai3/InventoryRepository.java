package org.example.btvn.bai3;

// Quản lý kho hàng
public interface InventoryRepository {
    int getStock(String foodId);
    double getPrice(String foodId);
    void updateStock(String foodId, int newQuantity);
}
