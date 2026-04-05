package org.example.btvn.bai3;

@Service
public class OrderFoodService {

    private final InventoryRepository inventoryRepository;
    private final UserAccountRepository userRepository;

    @org.example.btvn.bai3.Autowired
    public OrderFoodService(InventoryRepository inventoryRepository, UserAccountRepository userRepository) {
        this.inventoryRepository = inventoryRepository;
        this.userRepository = userRepository;
    }

    @org.example.btvn.bai3.Transactional
    public void processOrder(String userId, String foodId, int quantity) {
        int currentStock = inventoryRepository.getStock(foodId);
        if (currentStock < quantity) {
            throw new IllegalStateException("Thất bại: Món ăn này hiện đã hết hàng!");
        }

        double itemPrice = inventoryRepository.getPrice(foodId);
        double totalCost = itemPrice * quantity;
        double currentBalance = userRepository.getBalance(userId);

        if (currentBalance < totalCost) {
            throw new IllegalArgumentException("Thất bại: Tài khoản của bạn không đủ số dư để thanh toán!");
        }

        inventoryRepository.updateStock(foodId, currentStock - quantity);

        userRepository.updateBalance(userId, currentBalance - totalCost);

        System.out.println("Thành công: Đơn hàng cho " + foodId + " đã được xử lý. Chúc bạn ngon miệng!");
    }
}