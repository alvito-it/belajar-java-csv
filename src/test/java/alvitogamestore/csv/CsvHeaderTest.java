package alvitogamestore.csv;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CsvHeaderTest {
    @Test
    void createWithHeader() {
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("ID", "Full Name", "Age").get();

        try (FileWriter writer = new FileWriter("sample2.csv");
             CSVPrinter printer = new CSVPrinter(writer, format)) {
            printer.printRecord(1, "Muhammad Alvito Madisyahputra", 22);
            printer.printRecord(2, "Muhammad Rizky Putramadiansayh", 25);
            printer.flush();
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }

    @Test
    void readWithoutHeader() {
        try (FileReader reader = new FileReader("sample2.csv");
             CSVParser parser = CSVParser.parse(reader, CSVFormat.DEFAULT)) {
            parser.forEach(record -> {
                System.out.println("ID: " + record.get(0));
                System.out.println("Full Name: " + record.get(1));
                System.out.println("Age: " + record.get(2));
                System.out.println();
            });
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }

    @Test
    void readWithHeader() {
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().get();

        try (FileReader reader = new FileReader("sample2.csv");
             CSVParser parser = CSVParser.parse(reader, format)) {
            parser.forEach(record -> {
                System.out.println("ID: " + record.get("ID"));
                System.out.println("Full Name: " + record.get("Full Name"));
                System.out.println("Age: " + record.get("Age"));
                System.out.println();
            });
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
