package com.trendtrove.config;

import com.trendtrove.model.Product;
import com.trendtrove.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    // This runs once when Spring Boot starts and seeds the database
    // with the products from your original index.html
    @Bean
    public CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            if (repo.count() > 0) return; // don't duplicate on restart

            // ── Trending Now (Men) ──────────────────────────────────
            repo.save(new Product(null, "Urban Street Tee",   1049, "t-shirt.jpg",   "men",         "Premium cotton streetwear tee",        false));
            repo.save(new Product(null, "Denim Vibe Jacket",  2499, "denim.jpg",     "men",         "Classic denim jacket, slim fit",        false));
            repo.save(new Product(null, "Cargo Shorts",        899, "cargo.jpg",     "men",         "Relaxed cargo shorts with pockets",     false));
            repo.save(new Product(null, "Hoodie Classic",     1799, "hoodie.jpg",    "men",         "Cozy fleece hoodie",                    false));

            // ── New Arrivals ────────────────────────────────────────
            repo.save(new Product(null, "Floral Summer Dress", 1499, "dress.jpg",    "women",       "Light floral dress for summer",         true));
            repo.save(new Product(null, "Boho Crop Top",        799, "crop.jpg",     "women",       "Trendy crop top",                       true));
            repo.save(new Product(null, "Casual Sneakers",     9999, "sneakers.jpg", "accessories", "Comfortable everyday sneakers",         true));
            repo.save(new Product(null, "Classic Cap",          399, "cap.jpg",      "accessories", "Adjustable structured cap",             true));

            // ── Kids Collection ─────────────────────────────────────
            repo.save(new Product(null, "Kids T-Shirt",   249, "kids tshirt.jpg", "kids", "Comfortable and colorful 100% cotton tee", false));
            repo.save(new Product(null, "Kids Shoes",     399, "kids shoe.jpg",   "kids", "Durable and stylish outdoor shoes",        false));
            repo.save(new Product(null, "Kids Backpack",  499, "kids bag.jpg",    "kids", "Spacious lightweight school backpack",     false));

            System.out.println("✅ Trend-Trove: Product catalog loaded!");
        };
    }
}
