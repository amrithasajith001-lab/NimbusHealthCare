package helpers;

import com.github.javafaker.Faker;

public class TestDataGenerator {
    
    private static final Faker faker = new Faker();

    public static String generateRandomEmail() {
        return faker.internet().emailAddress();
    }

    public static String generateRandomPhone() {
        // Formatted to generic 10 digit or use standard faker format
        return faker.phoneNumber().cellPhone();
    }

    public static String generateRandomZipCode() {
        // Standard 5 digit zip code
        return faker.address().zipCode().substring(0, 5);
    }
    
    public static String generateRandomAddress() {
        return faker.address().streetAddress();
    }
    
    public static String generateRandomCity() {
        return faker.address().city();
    }
    
    public static String generateRandomFirstName() {
        return faker.name().firstName();
    }
    
    public static String generateRandomLastName() {
        return faker.name().lastName();
    }
}
