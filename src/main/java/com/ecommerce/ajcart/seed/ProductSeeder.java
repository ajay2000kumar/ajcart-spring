package com.ecommerce.ajcart.seed;

import com.ecommerce.ajcart.entity.Product;
import com.ecommerce.ajcart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if(productRepository.count() == 0){
            List<Product> demoProducts = List.of(
                    new Product(null, "Apple iPhone 15 Pro", 80000.00, "Latest Apple flagship phone with A17 chip", "Smartphone", 4.8, "Amazon", 10),
                    new Product(null, "Samsung Galaxy S24 Ultra", 95000.00, "High-end Samsung phone with great camera", "Smartphone", 4.7, "Flipkart", 15),
                    new Product(null, "Google Pixel 8 Pro", 72000.00, "Premium Google phone with top-notch AI camera", "Smartphone", 4.6, "Amazon", 20),
                    new Product(null, "OnePlus 12", 55000.00, "Powerful flagship killer smartphone", "Smartphone", 4.5, "OnePlus Store", 25),
                    new Product(null, "Xiaomi 14 Pro", 48000.00, "Affordable flagship with strong performance", "Smartphone", 4.3, "Mi Store", 30),
                    new Product(null, "Sony WH-1000XM5 Headphones", 29000.00, "Noise-cancelling wireless headphones", "Audio", 4.9, "Amazon", 50),
                    new Product(null, "Apple MacBook Air M3", 120000.00, "Lightweight laptop with M3 chip", "Laptop", 4.8, "Apple Store", 12),
                    new Product(null, "Dell XPS 15", 135000.00, "Premium ultrabook with 4K display", "Laptop", 4.7, "Dell Store", 8),
                    new Product(null, "Asus ROG Strix Gaming Laptop", 98000.00, "High-performance gaming laptop", "Laptop", 4.5, "Amazon", 18),
                    new Product(null, "HP Spectre x360", 110000.00, "2-in-1 premium ultrabook", "Laptop", 4.6, "HP Store", 16),
                    new Product(null, "LG OLED TV 55-inch", 95000.00, "4K UHD Smart OLED TV", "Television", 4.7, "Croma", 14),
                    new Product(null, "Samsung QLED TV 65-inch", 120000.00, "Premium QLED Smart TV", "Television", 4.8, "Reliance Digital", 10),
                    new Product(null, "Bose SoundLink Speaker", 18000.00, "Portable Bluetooth speaker", "Audio", 4.6, "Amazon", 35),
                    new Product(null, "Canon EOS R7 Camera", 135000.00, "Mirrorless camera with advanced autofocus", "Camera", 4.7, "Canon Store", 7),
                    new Product(null, "Nikon Z6 II Camera", 145000.00, "Professional mirrorless camera", "Camera", 4.8, "Flipkart", 6),
                    new Product(null, "Apple Watch Series 9", 45000.00, "Smartwatch with advanced health tracking", "Wearable", 4.7, "Apple Store", 20),
                    new Product(null, "Samsung Galaxy Watch 6", 32000.00, "Premium smartwatch for Android users", "Wearable", 4.5, "Samsung Store", 25),
                    new Product(null, "Logitech MX Master 3S Mouse", 8000.00, "Ergonomic wireless productivity mouse", "Accessories", 4.9, "Amazon", 40),
                    new Product(null, "Razer BlackWidow V4 Keyboard", 12000.00, "Mechanical gaming keyboard", "Accessories", 4.6, "Razer Store", 28),
                    new Product(null, "Sony PlayStation 5", 58000.00, "Next-gen gaming console", "Gaming", 4.9, "Amazon", 15)
            );
            productRepository.saveAll(demoProducts);
            System.out.println("seeded demo products");
        } else {
            System.out.println("Skipping product seeding!");
        }
    }
}
