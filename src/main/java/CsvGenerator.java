import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Random;

public class CsvGenerator {
    private static final String[] FIRST_NAMES_FEMALE = {"Anna", "Julia", "Katarzyna", "Ola", "Ewa", "Monika"};
    private static final String[] FIRST_NAMES_MALE = {"Michał", "Krzysztof", "Paweł", "Tomasz", "Dominik", "Piotr"};
    private static final String[] LAST_NAMES = {"Kowalski", "Nowak", "Wiśniewski", "Wójcik", "Lewandowski", "Szymański"};

    public static void main(String[] args) throws IOException {
        generateClientsCsv("clients4.csv", 10_000);
    }

    public static void generateClientsCsv(String fileName, int count) throws IOException {
        Random random = new Random();
        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("TYPE;FIRST_NAME;LAST_NAME;BIRTH_DATE;EMAIL;PHONE_NUMBER\n");

            for (int i = 1; i <= count; i++) {

                boolean male = random.nextBoolean();
                String firstName = male ?
                        FIRST_NAMES_MALE[random.nextInt(FIRST_NAMES_MALE.length)] :
                        FIRST_NAMES_FEMALE[random.nextInt(FIRST_NAMES_FEMALE.length)];

                String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];

                LocalDate birthDate = LocalDate.of(
                        1950 + random.nextInt(50),
                        1 + random.nextInt(12),
                        1 + random.nextInt(28)
                );
                String email = firstName.toLowerCase()
                        + "." + lastName.toLowerCase()
                        + "." + i
                        + "." + (1000 + random.nextInt(9000))
                        + "@onet.com";

                String phoneNumber = String.valueOf(700000000L + i);

                writer.write(
                        "CLIENT;" +
                                firstName + ";" +
                                lastName + ";" +
                                birthDate + ";" +
                                email + ";" +
                                phoneNumber + "\n"
                );
            }
        }
    }
}
