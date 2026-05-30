package dto;

import com.github.javafaker.Faker;

public class ContactFactory {

    public static Contact getContact(String salutation, String firstName, String lastName, String optedOut,
                                     String invalid, String partner) {
        Faker faker = new Faker();
        return new Contact(salutation, firstName, lastName, invalid, faker.phoneNumber().phoneNumber(),
                faker.phoneNumber().phoneNumber(), faker.job().position(), faker.commerce().department(),
                faker.name().username(), optedOut, invalid, faker.address().streetAddress(),
                faker.address().streetAddress(), faker.address().city(), faker.address().city(),
                faker.address().state(), faker.address().state(), faker.address().zipCode(),
                faker.address().zipCode(), faker.address().country(), faker.address().country(),
                faker.commerce().productName(), partner);
    }
}
