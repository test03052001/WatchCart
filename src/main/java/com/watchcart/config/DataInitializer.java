package com.watchcart.config;

import com.watchcart.entity.Category;
import com.watchcart.entity.Watch;
import com.watchcart.repository.CategoryRepository;
import com.watchcart.repository.WatchRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final WatchRepository watchRepository;

    public DataInitializer(CategoryRepository categoryRepository, WatchRepository watchRepository) {
        this.categoryRepository = categoryRepository;
        this.watchRepository = watchRepository;
    }

    @Override
    public void run(String... args) {
        if (watchRepository.count() > 0) {
            return;
        }

        Category luxury = saveCategory("Luxury", "Premium luxury timepieces");
        Category sports = saveCategory("Sports", "Durable sports and dive watches");
        Category smart = saveCategory("Smart", "Connected smart watches");

        saveWatch("Submariner Date", "Rolex", new BigDecimal("9550.00"),
                "Iconic dive watch with ceramic bezel.", luxury, 5, true);
        saveWatch("Speedmaster Moonwatch", "Omega", new BigDecimal("6300.00"),
                "Legendary chronograph worn on the moon.", luxury, 8, true);
        saveWatch("Fenix 7 Sapphire", "Garmin", new BigDecimal("899.99"),
                "GPS multisport watch with sapphire lens.", smart, 20, true);
        saveWatch("Prospex Turtle", "Seiko", new BigDecimal("495.00"),
                "Automatic diver with classic turtle case.", sports, 15, false);
    }

    private Category saveCategory(String name, String description) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        return categoryRepository.save(category);
    }

    private void saveWatch(String name, String brand, BigDecimal price, String description,
                           Category category, int stock, boolean featured) {
        Watch watch = new Watch();
        watch.setName(name);
        watch.setBrand(brand);
        watch.setPrice(price);
        watch.setDescription(description);
        watch.setImageUrl("https://example.com/" + brand.toLowerCase() + ".jpg");
        watch.setStock(stock);
        watch.setFeatured(featured);
        watch.setCategory(category);
        watchRepository.save(watch);
    }
}
