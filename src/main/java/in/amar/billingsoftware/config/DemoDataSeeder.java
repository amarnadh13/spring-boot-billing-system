package in.amar.billingsoftware.config;

import in.amar.billingsoftware.entity.*;
import in.amar.billingsoftware.io.PaymentDetails;
import in.amar.billingsoftware.io.PaymentMethod;
import in.amar.billingsoftware.repository.CategoryRepository;
import in.amar.billingsoftware.repository.ItemRepository;
import in.amar.billingsoftware.repository.OrderEntityRepository;
import in.amar.billingsoftware.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.demo.enabled", havingValue = "true")
public class DemoDataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;
    private final OrderEntityRepository orderRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        ensureDemoUsers();
        ensureDemoCatalogAndOrders();
    }

    @EventListener(AuthenticationSuccessEvent.class)
    @Transactional
    public void onLoginSuccess() {
        ensureDemoCatalogAndOrders();
    }

    private void ensureDemoUsers() {
        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
            userRepository.save(UserEntity.builder()
                    .userId("demo-admin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("Admin123"))
                    .role("ROLE_ADMIN")
                    .name("Demo Admin")
                    .build());
        }

        if (userRepository.findByEmail("user@example.com").isEmpty()) {
            userRepository.save(UserEntity.builder()
                    .userId("demo-user")
                    .email("user@example.com")
                    .password(passwordEncoder.encode("User123"))
                    .role("ROLE_USER")
                    .name("Demo Cashier")
                    .build());
        }
    }

    private void ensureDemoCatalogAndOrders() {
        CategoryEntity beverages = null;
        CategoryEntity snacks = null;

        if (categoryRepository.count() == 0) {
            beverages = categoryRepository.save(CategoryEntity.builder()
                    .categoryId("demo-cat-1")
                    .name("Beverages")
                    .description("Hot and cold drinks")
                    .imgUrl("/demo/beverages.svg")
                    .build());

            snacks = categoryRepository.save(CategoryEntity.builder()
                    .categoryId("demo-cat-2")
                    .name("Snacks")
                    .description("Quick bites and bakery items")
                    .imgUrl("/demo/snacks.svg")
                    .build());
        } else {
            List<CategoryEntity> existing = categoryRepository.findAll();
            beverages = existing.get(0);
            snacks = existing.size() > 1 ? existing.get(1) : existing.get(0);
        }

        if (itemRepository.count() == 0) {
            itemRepository.saveAll(List.of(
                    ItemEntity.builder()
                            .itemId("demo-item-1")
                            .name("Cold Coffee")
                            .price(new BigDecimal("120.00"))
                            .description("Iced brewed coffee with milk")
                            .imgUrl("/demo/coffee.svg")
                            .category(beverages)
                            .build(),
                    ItemEntity.builder()
                            .itemId("demo-item-2")
                            .name("Masala Tea")
                            .price(new BigDecimal("40.00"))
                            .description("Fresh spiced tea")
                            .imgUrl("/demo/tea.svg")
                            .category(beverages)
                            .build(),
                    ItemEntity.builder()
                            .itemId("demo-item-3")
                            .name("Veg Sandwich")
                            .price(new BigDecimal("90.00"))
                            .description("Grilled cheese & vegetable sandwich")
                            .imgUrl("/demo/sandwich.svg")
                            .category(snacks)
                            .build(),
                    ItemEntity.builder()
                            .itemId("demo-item-4")
                            .name("Butter Croissant")
                            .price(new BigDecimal("75.00"))
                            .description("Flaky baked pastry")
                            .imgUrl("/demo/croissant.svg")
                            .category(snacks)
                            .build()
            ));
        }

        if (orderRepository.count() == 0) {
            orderRepository.save(OrderEntity.builder()
                    .customerName("Rahul Sharma")
                    .phoneNumber("9876543210")
                    .subTotal(210.0)
                    .tax(21.0)
                    .grandTotal(231.0)
                    .paymentMethod(PaymentMethod.CASH)
                    .paymentDetails(PaymentDetails.builder()
                            .status(PaymentDetails.PaymentStatus.COMPLETED)
                            .build())
                    .items(List.of(
                            OrderItemEntity.builder()
                                    .itemId("demo-item-1")
                                    .name("Cold Coffee")
                                    .price(120.0)
                                    .quantity(1)
                                    .build(),
                            OrderItemEntity.builder()
                                    .itemId("demo-item-3")
                                    .name("Veg Sandwich")
                                    .price(90.0)
                                    .quantity(1)
                                    .build()
                    ))
                    .build());
        }
    }
}