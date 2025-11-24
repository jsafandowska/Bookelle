package com.bookelle.validation;

import org.apache.commons.lang3.RandomStringUtils;
import com.bookelle.model.Client;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class ClientCsvGenerator {

    private static final String[] FIRST_NAMES = {"Anna", "Piotr", "Kasia", "Tomasz", "Julia", "Michał", "Agnieszka", "Krzysztof"};
    private static final String[] LAST_NAMES = {"Kowalski", "Nowak", "Wiśniewski", "Wójcik", "Kowalczyk", "Kamińska", "Zieliński"};

    public static void generateCsv(String filePath, int count) throws IOException {
        Set<String> usedEmails = new HashSet<>();

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("type,firstName,lastName,dateOfBirth,email,phoneNumber");

            int generated = 0;
            while (generated < count) {
                Client client = generateRandomClient();
                String email = client.getEmail();

                if (usedEmails.add(email)) { // jeśli email unikalny, dodajemy do pliku
                    writer.printf("%s,%s,%s,%s,%s,%s%n",
                            client.getType(),
                            client.getFirstName(),
                            client.getLastName(),
                            client.getDateOfBirth(),
                            email,
                            client.getPhoneNumber());
                    generated++;
                }
                // w przeciwnym razie pętla się powtarza
            }
        }
    }

    private static Client generateRandomClient() {
        Random random = new Random();
        String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        LocalDate dateOfBirth = LocalDate.of(1970 + random.nextInt(30), 1 + random.nextInt(12), 1 + random.nextInt(28));

        // większa różnorodność maili (unikalność)
        String suffix = RandomStringUtils.randomAlphanumeric(5).toLowerCase();
        String email = (firstName + "." + lastName + suffix + "@example.com").toLowerCase();

        String phoneNumber = "500" + RandomStringUtils.randomNumeric(6);

        return new Client("client", firstName, lastName, dateOfBirth, email, phoneNumber);
    }

    public static void main(String[] args) throws IOException {
        generateCsv("clients.csv", 1000);
        System.out.println("Plik clients.csv został wygenerowany.");
    }
}
