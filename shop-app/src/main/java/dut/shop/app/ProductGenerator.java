package dut.shop.app;

import com.github.javafaker.Faker;
import dut.shop.storage.model.Clothing;
import dut.shop.storage.model.Electronics;

public class ProductGenerator {
    private final Faker faker = new Faker();

    public Electronics electronics() {
        return Electronics.builder()
                .name(faker.commerce().productName())
                .brand(faker.company().name())
                .price(faker.number().randomDouble(2, 1000, 60000))
                .warrantyMonths(faker.number().numberBetween(6, 37))
                .build();
    }

    public Clothing clothing() {
        return Clothing.builder()
                .name(faker.commerce().productName())
                .size(faker.options().option("XS", "S", "M", "L", "XL"))
                .material(faker.commerce().material())
                .color(faker.color().name())
                .price(faker.number().randomDouble(2, 200, 5000))
                .build();
    }

    public int quantity() {
        return faker.number().numberBetween(1, 5);
    }
}
