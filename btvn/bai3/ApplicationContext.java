package org.example.btvn.bai3;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class ApplicationContext {

    private final Map<Class<?>, Object> beans = new HashMap<>();

    public ApplicationContext() {
        // For simplicity, we'll manually register our components.
        // A real-world scenario would use classpath scanning.
        InventoryRepository inventoryRepository = new InventoryRepositoryImpl();
        UserAccountRepository userAccountRepository = new UserAccountRepositoryImpl();
        beans.put(InventoryRepository.class, inventoryRepository);
        beans.put(UserAccountRepository.class, userAccountRepository);

        try {
            Constructor<OrderFoodService> constructor = OrderFoodService.class.getConstructor(InventoryRepository.class, UserAccountRepository.class);
            OrderFoodService orderFoodService = constructor.newInstance(inventoryRepository, userAccountRepository);
            beans.put(OrderFoodService.class, orderFoodService);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to instantiate OrderFoodService", e);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T getBean(Class<T> clazz) {
        return (T) beans.get(clazz);
    }
}
