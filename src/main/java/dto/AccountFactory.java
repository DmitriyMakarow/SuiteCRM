package dto;

import com.github.javafaker.Faker;

public class AccountFactory {

    public static Account getAccount(String name, String type, String industry, String optedOut, String invalid) {
        Faker faker = new Faker();
        return new Account(name, faker.phoneNumber().phoneNumber(), faker.phoneNumber().phoneNumber(),
                faker.internet().url(), faker.address().streetAddress(), faker.address().streetAddress(),
                faker.address().city(), faker.address().city(), faker.address().state(), faker.address().state(),
                faker.address().zipCode(), faker.address().zipCode(), faker.address().country(),
                faker.address().country(), faker.job().position(), type, industry, optedOut, invalid,
                faker.commerce().material(), faker.commerce().productName());
    }
}
