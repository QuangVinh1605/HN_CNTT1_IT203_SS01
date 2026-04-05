package org.example.btvn.bai3;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ApplicationContext();
        OrderFoodService orderFoodService = context.getBean(OrderFoodService.class);

        System.out.println("--- Trường hợp 1: Đặt hàng thành công ---");
        try {
            orderFoodService.processOrder("U001", "F001", 2);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        System.out.println("\n--- Trường hợp 2: Không đủ hàng trong kho ---");
        try {
            orderFoodService.processOrder("U001", "F002", 10);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        System.out.println("\n--- Trường hợp 3: Không đủ số dư ---");
        try {
            orderFoodService.processOrder("U002", "F001", 3);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        
        System.out.println("\n--- Trường hợp 4: Đặt hàng thành công lần 2 ---");
        try {
            orderFoodService.processOrder("U001", "F002", 1);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
